package com.sky.mapper;

import com.sky.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.Map;

@Mapper
public interface UserMapper {
    @Select("select * from user where username=#{username}")
    User getByUsername(String username);
    void insert(User user);
    @Select("select *from user where id=#{userId}")
    User getById(Long userId);
    void update(User user);
    Integer countByMap(Map map);
}
