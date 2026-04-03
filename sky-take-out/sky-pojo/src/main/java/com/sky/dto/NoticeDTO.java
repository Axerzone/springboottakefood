package com.sky.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class NoticeDTO implements Serializable {
    private Long id;
    private Integer type;
    private String title;
    private String content;
    private Integer status;
    private Integer priority;
}
