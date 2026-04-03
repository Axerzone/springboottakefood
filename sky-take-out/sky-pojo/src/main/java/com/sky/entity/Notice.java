package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notice implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final Integer TYPE_SYSTEM = 1;      // 系统通知
    public static final Integer TYPE_PROMOTION = 2;   // 促销通知
    public static final Integer TYPE_HOLIDAY = 3;     // 节日通知

    private Long id;
    private Integer type;
    private String title;
    private String content;
    private Integer status;
    private Integer priority;
    private LocalDateTime publishTime;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Long createUser;
    private Long updateUser;
}
