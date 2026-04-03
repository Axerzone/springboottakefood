package com.sky.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class UserPageQueryDTO implements Serializable {
    private int page;
    private int pageSize;
    private String name;
    private String phone;
}
