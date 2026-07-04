package com.paperops.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 示例实体，仅用于演示 MyBatis-Plus 实体/表映射的写法，可在接入真实业务时删除。
 */
@Data
@TableName("demo")
public class DemoEntity implements Serializable {

  @TableId(type = IdType.AUTO)
  private Long id;

  private String name;

  private LocalDateTime createTime;
}
