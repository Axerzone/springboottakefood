package com.sky.controller.user;

import com.sky.dto.ReviewSubmitDTO;
import com.sky.result.Result;
import com.sky.service.ReviewService;
import com.sky.vo.ReviewVO;
import com.sky.context.BaseContext;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/user/review")
@Api(tags = "用户评价相关接口")
@Slf4j
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping("/submit")
    @ApiOperation("提交评价")
    public Result<String> submit(@RequestBody ReviewSubmitDTO dto) {
        Long userId = BaseContext.getCurrentId();
        log.info("用户提交评价：userId={}, dto={}", userId, dto);
        reviewService.submit(dto, userId);
        return Result.success();
    }

    @GetMapping("/my")
    @ApiOperation("我的评价列表")
    public Result<List<ReviewVO>> myReviews() {
        Long userId = BaseContext.getCurrentId();
        List<ReviewVO> list = reviewService.myReviews(userId);
        return Result.success(list);
    }

    @GetMapping("/{id}")
    @ApiOperation("评价详情")
    public Result<ReviewVO> getById(@PathVariable Long id) {
        return Result.success(reviewService.getById(id));
    }
}
