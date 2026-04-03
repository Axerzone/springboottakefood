package com.sky.controller.user;

import com.sky.result.Result;
import com.sky.service.CouponService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.sky.entity.Coupon;
import java.util.List;

@RestController
@RequestMapping("/user/coupon")
@Api(tags = "用户端优惠券相关接口")
@Slf4j
public class UserCouponController {

    @Autowired
    private CouponService couponService;

    @GetMapping("/list")
    @ApiOperation("可用优惠券列表")
    public Result<List<Coupon>> list() {
        List<Coupon> list = couponService.listActive();
        return Result.success(list);
    }
}
