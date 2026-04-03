package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CouponDish implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private Long couponId;
    private Long dishId;
    private Long setmealId;
}
