package com.sky.controller.admin;

import com.sky.dto.ReviewPageQueryDTO;
import com.sky.dto.ReviewReplyDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.ReviewService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/review")
@Api(tags = "评价管理相关接口")
@Slf4j
public class ReviewManagementController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/page")
    @ApiOperation("评价分页查询")
    public Result<PageResult> page(ReviewPageQueryDTO dto) {
        log.info("评价分页查询：{}", dto);
        PageResult pageResult = reviewService.pageQuery(dto);
        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    @ApiOperation("评价详情")
    public Result<?> getById(@PathVariable Long id) {
        return Result.success(reviewService.getById(id));
    }

    @PutMapping("/reply")
    @ApiOperation("商家回复评价")
    public Result<String> reply(@RequestBody ReviewReplyDTO dto) {
        log.info("商家回复评价：{}", dto);
        reviewService.reply(dto);
        return Result.success();
    }

    @PostMapping("/status/{status}")
    @ApiOperation("启用禁用评价")
    public Result<String> startOrStop(@PathVariable Integer status, Long id) {
        log.info("设置评价状态：id={}, status={}", id, status);
        reviewService.updateStatus(id, status);
        return Result.success();
    }
}
