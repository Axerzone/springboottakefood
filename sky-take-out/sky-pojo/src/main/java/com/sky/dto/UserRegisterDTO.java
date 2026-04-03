package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * C端用户注册
 */
@Data
public class UserRegisterDTO implements Serializable {

    private String username;

    private String password;

    private String confirmPassword;

    private String name;

    private String phone;

    private String sex;

    private String idNumber;

    private String avatar;
}