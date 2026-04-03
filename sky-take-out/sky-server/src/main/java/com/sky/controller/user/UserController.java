package com.sky.controller.user;

import com.sky.constant.JwtClaimsConstant;
import com.sky.dto.UserLoginDTO;
import com.sky.dto.UserRegisterDTO;
import com.sky.entity.User;
import com.sky.properties.JwtProperties;
import com.sky.result.Result;
import com.sky.service.UserService;
import com.sky.utils.JwtUtil;
import com.sky.vo.UserLoginVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/*
用户登录相关接口
 */
@RestController
@RequestMapping("/user/user")
@Api(tags = "用户端登录")
@Slf4j
public class UserController {
    @Autowired
    private JwtProperties jwtProperties;
    @Autowired
    private UserService userService;
    @ApiOperation("用户登录")
    @PostMapping("/login")
    public Result<UserLoginVO> login(@RequestBody UserLoginDTO userLoginDTO){
        log.info("用户登录：{}",userLoginDTO);
        User user = userService.login(userLoginDTO);
        //生成JWT令牌
       Map<String, Object> map = new HashMap<>();
       map.put(JwtClaimsConstant.USER_ID,user.getId());
        String token = JwtUtil.createJWT(jwtProperties.getUserSecretKey(),
                jwtProperties.getUserTtl(),
                map);
        UserLoginVO loginVO = UserLoginVO.builder()
                .id(user.getId())
                .token(token).build();
        return Result.success(loginVO);
    }

    @ApiOperation("用户注册")
    @PostMapping("/register")
    public Result register(@RequestBody UserRegisterDTO userRegisterDTO) {
        log.info("用户注册：{}", userRegisterDTO);
        userService.register(userRegisterDTO);
        return Result.success();
    }

    @ApiOperation("用户退出登录")
    @PostMapping("/logout")
    public Result<String> logout() {
        log.info("用户退出登录");
        // 因为JWT是无状态的，前端清除本地存储的token即可，后端可以直接返回成功
        return Result.success("退出成功");
    }

    @ApiOperation("获取当前登录用户信息")
    @GetMapping("/info")
    public Result<User> getCurrentUserInfo() {
        log.info("获取当前登录用户信息");
        User user = userService.getCurrentUserInfo();
        return Result.success(user);
    }

    @ApiOperation("修改当前登录用户信息")
    @PutMapping("/update")
    public Result updateUserInfo(@RequestBody User user) {
        log.info("修改当前登录用户信息：{}", user);
        userService.updateUserInfo(user);
        return Result.success();
    }
}
