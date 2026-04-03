package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Coupon implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final Integer TYPE_FULL_REDUCE = 1;   // 满减
    public static final Integer TYPE_DISCOUNT = 2;       // 折扣
    public static final Integer TYPE_DIRECT = 3;          // 立减
    public static final Integer SCOPE_ALL = 1;            // 全场
    public static final Integer SCOPE_SPECIFIC = 2;      // 指定商品/套餐

    private Long id;
    private String name;
    private Integer type;
    private BigDecimal thresholdAmount;
    private BigDecimal discountValue;
    private BigDecimal maxDiscount;
    private LocalDateTime validFrom;
    private LocalDateTime validUntil;
    private Integer totalQuantity;
    private Integer usedQuantity;
    private Integer perUserLimit;
    private Integer scopeType;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Long createUser;
    private Long updateUser;
}
