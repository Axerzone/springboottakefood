package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewVO implements Serializable {
    private Long id;
    private Long userId;
    private String userName;
    private String userAvatar;
    private Long orderId;
    private Long dishId;
    private String dishName;
    private Integer score;
    private String content;
    private List<String> imageList;
    private String replyContent;
    private LocalDateTime replyTime;
    private Integer status;
    private LocalDateTime createTime;
}
