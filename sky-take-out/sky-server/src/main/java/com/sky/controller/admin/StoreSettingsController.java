package com.sky.controller.admin;

import com.sky.dto.StoreSettingsDTO;
import com.sky.result.Result;
import com.sky.service.StoreSettingsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/store")
@Api(tags = "店铺设置相关接口")
@Slf4j
public class StoreSettingsController {

    @Autowired
    private StoreSettingsService storeSettingsService;

    @GetMapping("/settings")
    @ApiOperation("获取店铺设置")
    public Result<?> getSettings() {
        return Result.success(storeSettingsService.get());
    }

    @PutMapping("/settings")
    @ApiOperation("保存店铺设置")
    public Result<String> updateSettings(@RequestBody StoreSettingsDTO dto) {
        log.info("保存店铺设置：{}", dto);
        storeSettingsService.update(dto);
        return Result.success();
    }
}
