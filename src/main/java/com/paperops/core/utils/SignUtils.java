package com.paperops.core.utils;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class SignUtils {

  private SignUtils() {}

  public static String getDigesterInfo(String accessKey, String accessSecret) {
    StringBuilder sb = new StringBuilder();
    String currentMinutes = new SimpleDateFormat("yyyyMMddHHmm").format(new Date());
    try {
      String data = accessKey + accessSecret.substring(0, 10) + currentMinutes;
      MessageDigest md = MessageDigest.getInstance("SHA-512");
      md.update(data.getBytes());
      for (byte b : md.digest()) {
        sb.append(String.format("%02x", b));
      }
    } catch (NoSuchAlgorithmException e) {
      throw new IllegalStateException("SHA-512 not available", e);
    }
    return sb.toString();
  }
}
