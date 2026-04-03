package com.sky.controller.admin;

import com.sky.dto.NoticeDTO;
import com.sky.dto.NoticePageQueryDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.NoticeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/notice")
@Api(tags = "运营通知相关接口")
@Slf4j
public class NoticeController {

    @Autowired
    private NoticeService noticeService;

    @PostMapping
    @ApiOperation("发布通知")
    public Result<String> save(@RequestBody NoticeDTO dto) {
        log.info("发布通知：{}", dto);
        noticeService.save(dto);
        return Result.success();
    }

    @GetMapping("/page")
    @ApiOperation("通知分页查询")
    public Result<PageResult> page(NoticePageQueryDTO dto) {
        log.info("通知分页查询：{}", dto);
        PageResult pageResult = noticeService.pageQuery(dto);
        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    @ApiOperation("通知详情")
    public Result<?> getById(@PathVariable Long id) {
        return Result.success(noticeService.getById(id));
    }

    @PutMapping
    @ApiOperation("修改通知")
    public Result<String> update(@RequestBody NoticeDTO dto) {
        log.info("修改通知：{}", dto);
        noticeService.update(dto);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除通知")
    public Result<String> deleteById(@PathVariable Long id) {
        log.info("删除通知：{}", id);
        noticeService.deleteById(id);
        return Result.success();
    }

    @PostMapping("/status/{status}")
    @ApiOperation("上线/下线通知")
    public Result<String> startOrStop(@PathVariable("status") Integer status, Long id) {
        log.info("设置通知状态：id={}, status={}", id, status);
        noticeService.startOrStop(status, id);
        return Result.success();
    }
}
