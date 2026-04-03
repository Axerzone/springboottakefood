package com.sky.vo;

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
public class NoticeVO implements Serializable {
    private Long id;
    private Integer type;
    private String typeName;
    private String title;
    private String content;
    private Integer status;
    private Integer priority;
    private LocalDateTime publishTime;
    private LocalDateTime createTime;
}
