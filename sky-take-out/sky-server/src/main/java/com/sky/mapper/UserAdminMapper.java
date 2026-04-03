package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.UserPageQueryDTO;
import com.sky.entity.User;
import com.sky.vo.UserStatisticsVO;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserAdminMapper {
    Page<User> pageQuery(UserPageQueryDTO dto);

    @Select("select * from user where id = #{id}")
    User getById(Long id);

    UserStatisticsVO getStatisticsById(Long id);
}
