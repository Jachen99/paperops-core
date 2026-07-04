package com.paperops.core.utils;

import com.alibaba.fastjson.JSON;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import lombok.extern.slf4j.Slf4j;
import okhttp3.FormBody;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

@Slf4j
public class OkHttpSSLUtils {

  private static volatile OkHttpClient okHttpClient;

  private Map<String, String> headerMap;
  private Map<String, Object> paramMap;
  private String url;
  private Request.Builder request;

  private OkHttpSSLUtils() {
    if (okHttpClient == null) {
      synchronized (OkHttpSSLUtils.class) {
        if (okHttpClient == null) {
          okHttpClient =
              new OkHttpClient.Builder()
                  .connectTimeout(2000, TimeUnit.SECONDS)
                  .writeTimeout(2000, TimeUnit.SECONDS)
                  .readTimeout(2000, TimeUnit.SECONDS)
                  .hostnameVerifier((hostName, session) -> true)
                  .addInterceptor(new RetryInterceptor(3, 300))
                  .retryOnConnectionFailure(true)
                  .build();
        }
      }
    }
  }

  public static OkHttpSSLUtils builder() {
    return new OkHttpSSLUtils();
  }

  public OkHttpSSLUtils url(String url) {
    this.url = url;
    return this;
  }

  public OkHttpSSLUtils addParam(String key, Object value) {
    if (paramMap == null) {
      paramMap = new LinkedHashMap<>(16);
    }
    if (Objects.nonNull(value)) {
      paramMap.put(key, value);
    }
    return this;
  }

  public OkHttpSSLUtils addHeader(String key, String value) {
    if (headerMap == null) {
      headerMap = new LinkedHashMap<>(16);
    }
    headerMap.put(key, value);
    return this;
  }

  public OkHttpSSLUtils post(boolean isJsonPost) {
    RequestBody requestBody;
    if (isJsonPost) {
      String json = paramMap == null ? "" : JSON.toJSONString(paramMap);
      requestBody =
          RequestBody.create(json, MediaType.parse("application/json; charset=utf-8"));
    } else {
      FormBody.Builder formBody = new FormBody.Builder();
      if (paramMap != null) {
        paramMap.forEach((key, value) -> formBody.add(key, String.valueOf(value)));
      }
      requestBody = formBody.build();
    }
    request = new Request.Builder().post(requestBody).url(url);
    return this;
  }

  public String sync() {
    setHeader(request);
    try (Response response = okHttpClient.newCall(request.build()).execute()) {
      ResponseBody body = response.body();
      return body == null ? "" : body.string();
    } catch (IOException e) {
      log.error("http 请求异常：{}", e.getMessage());
      return "请求失败：" + e.getMessage();
    }
  }

  private void setHeader(Request.Builder requestBuilder) {
    if (headerMap != null) {
      headerMap.forEach(requestBuilder::addHeader);
    }
  }

  static class RetryInterceptor implements Interceptor {
    private final int retryCount;
    private final int retryIntervalMs;

    RetryInterceptor(int retryCount, int retryIntervalMs) {
      this.retryCount = retryCount;
      this.retryIntervalMs = retryIntervalMs;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
      return retry(chain, 0);
    }

    private Response retry(Chain chain, int count) throws IOException {
      Request request = chain.request();
      try {
        return chain.proceed(request);
      } catch (Exception e) {
        if (retryCount > count) {
          try {
            Thread.sleep(retryIntervalMs);
          } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            throw new IOException(interrupted);
          }
          return retry(chain, count + 1);
        }
        throw e instanceof IOException ? (IOException) e : new IOException(e);
      }
    }
  }
}
