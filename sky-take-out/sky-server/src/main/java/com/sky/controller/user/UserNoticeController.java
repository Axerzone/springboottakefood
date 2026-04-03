package com.sky.controller.user;

import com.sky.result.Result;
import com.sky.service.NoticeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.sky.entity.Notice;
import java.util.List;

@RestController
@RequestMapping("/user/notice")
@Api(tags = "用户端通知相关接口")
@Slf4j
public class UserNoticeController {

    @Autowired
    private NoticeService noticeService;

    @GetMapping("/list")
    @ApiOperation("通知列表")
    public Result<List<Notice>> list() {
        List<Notice> list = noticeService.listActive();
        return Result.success(list);
    }
}
