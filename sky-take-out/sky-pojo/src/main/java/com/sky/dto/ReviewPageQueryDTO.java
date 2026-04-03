package com.sky.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class ReviewPageQueryDTO implements Serializable {
    private int page;
    private int pageSize;
    private Integer score;
    private Long dishId;
    private String beginTime;
    private String endTime;
}
