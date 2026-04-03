package com.sky.controller.admin;

import com.sky.dto.UserPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.UserAdminService;
import com.sky.vo.UserStatisticsVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/user")
@Api(tags = "用户管理相关接口")
@Slf4j
public class UserManagementController {

    @Autowired
    private UserAdminService userAdminService;

    @GetMapping("/page")
    @ApiOperation("用户分页查询")
    public Result<PageResult> page(UserPageQueryDTO dto) {
        log.info("用户分页查询：{}", dto);
        PageResult pageResult = userAdminService.pageQuery(dto);
        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    @ApiOperation("用户详情（含统计）")
    public Result<UserStatisticsVO> getById(@PathVariable Long id) {
        return Result.success(userAdminService.getStatisticsById(id));
    }
}
