package com.sky.controller.admin;

import com.sky.dto.CouponDTO;
import com.sky.dto.CouponPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.CouponService;
import com.sky.vo.CouponVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/coupon")
@Api(tags = "优惠券管理相关接口")
@Slf4j
public class CouponController {

    @Autowired
    private CouponService couponService;

    @PostMapping
    @ApiOperation("新增优惠券")
    public Result<String> save(@RequestBody CouponDTO couponDTO) {
        log.info("新增优惠券：{}", couponDTO);
        couponService.save(couponDTO);
        return Result.success();
    }

    @GetMapping("/page")
    @ApiOperation("优惠券分页查询")
    public Result<PageResult> page(CouponPageQueryDTO dto) {
        log.info("优惠券分页查询：{}", dto);
        PageResult pageResult = couponService.pageQuery(dto);
        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    @ApiOperation("优惠券详情")
    public Result<CouponVO> getById(@PathVariable Long id) {
        return Result.success(couponService.getById(id));
    }

    @PutMapping
    @ApiOperation("修改优惠券")
    public Result<String> update(@RequestBody CouponDTO couponDTO) {
        log.info("修改优惠券：{}", couponDTO);
        couponService.update(couponDTO);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除优惠券")
    public Result<String> deleteById(@PathVariable Long id) {
        log.info("删除优惠券：{}", id);
        couponService.deleteById(id);
        return Result.success();
    }

    @PostMapping("/status/{status}")
    @ApiOperation("启用禁用优惠券")
    public Result<String> startOrStop(@PathVariable("status") Integer status, Long id) {
        log.info("设置优惠券状态：id={}, status={}", id, status);
        couponService.startOrStop(status, id);
        return Result.success();
    }
}
