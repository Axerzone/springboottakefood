package com.sky.service.impl;

import com.sky.constant.MessageConstant;
import com.sky.context.BaseContext;
import com.sky.dto.UserLoginDTO;
import com.sky.dto.UserRegisterDTO;
import com.sky.entity.User;
import com.sky.exception.BaseException;
import com.sky.exception.LoginFailedException;
import com.sky.mapper.UserMapper;
import com.sky.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(UserLoginDTO userLoginDTO) {
        String username = userLoginDTO.getUsername();
        String password = userLoginDTO.getPassword();

        // 校验参数
        if (!StringUtils.hasLength(username) || !StringUtils.hasLength(password)) {
            throw new LoginFailedException("用户名和密码不能为空");
        }

        // 根据用户名查询数据库中的数据
        User user = userMapper.getByUsername(username);

        // 如果没有查询到则返回登录失败错误
        if (user == null) {
            throw new LoginFailedException("账号不存在");
        }

        // 密码比对（MD5加密）
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!password.equals(user.getPassword())) {
            throw new LoginFailedException("密码错误");
        }

        return user;
    }

    @Override
    public void register(UserRegisterDTO userRegisterDTO) {
        // 参数校验
        if (!StringUtils.hasLength(userRegisterDTO.getUsername()) ||
            !StringUtils.hasLength(userRegisterDTO.getPassword()) ||
            !StringUtils.hasLength(userRegisterDTO.getName()) ||
            !StringUtils.hasLength(userRegisterDTO.getPhone()) ||
            !StringUtils.hasLength(userRegisterDTO.getSex()) ||
            !StringUtils.hasLength(userRegisterDTO.getIdNumber())) {
            throw new BaseException("必填参数不能为空");
        }

        // 校验两次密码是否一致
        if (!userRegisterDTO.getPassword().equals(userRegisterDTO.getConfirmPassword())) {
            throw new BaseException("两次输入的密码不一致");
        }

        // 性别校验
        if (!"男".equals(userRegisterDTO.getSex()) && !"女".equals(userRegisterDTO.getSex())) {
            throw new BaseException("性别只能是男或女");
        }

        // 手机号格式校验简单示例
        if (!userRegisterDTO.getPhone().matches("^1[3-9]\\d{9}$")) {
            throw new BaseException("手机号格式不正确");
        }

        // 身份证号格式校验简单示例
        if (!userRegisterDTO.getIdNumber().matches("(^\\d{15}$)|(^\\d{18}$)|(^\\d{17}(\\d|X|x)$)")) {
            throw new BaseException("身份证号格式不正确");
        }

        // 检查用户名是否已存在
        User existUser = userMapper.getByUsername(userRegisterDTO.getUsername());
        if (existUser != null) {
            throw new BaseException("用户名已存在");
        }

        // 密码加密
        String md5Password = DigestUtils.md5DigestAsHex(userRegisterDTO.getPassword().getBytes());

        // 封装实体并插入数据库
        User user = User.builder()
                .username(userRegisterDTO.getUsername())
                .password(md5Password)
                .name(userRegisterDTO.getName())
                .phone(userRegisterDTO.getPhone())
                .sex(userRegisterDTO.getSex())
                .idNumber(userRegisterDTO.getIdNumber())
                .avatar(userRegisterDTO.getAvatar())
                .createTime(LocalDateTime.now())
                .build();

        userMapper.insert(user);
    }

    @Override
    public User getCurrentUserInfo() {
        Long userId = BaseContext.getCurrentId();
        return userMapper.getById(userId);
    }

    @Override
    public void updateUserInfo(User user) {
        // 设置当前用户ID，防止越权修改
        user.setId(BaseContext.getCurrentId());
        
        // 如果有密码修改，需要加密
        if (StringUtils.hasLength(user.getPassword())) {
            String md5Password = DigestUtils.md5DigestAsHex(user.getPassword().getBytes());
            user.setPassword(md5Password);
        }
        
        // 如果修改了用户名，需要校验是否重复
        if (StringUtils.hasLength(user.getUsername())) {
            User existUser = userMapper.getByUsername(user.getUsername());
            if (existUser != null && !existUser.getId().equals(user.getId())) {
                throw new BaseException("用户名已存在");
            }
        }
        
        userMapper.update(user);
    }
}
