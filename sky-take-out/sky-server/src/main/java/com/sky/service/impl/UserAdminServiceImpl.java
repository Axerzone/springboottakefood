package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.dto.UserPageQueryDTO;
import com.sky.entity.User;
import com.sky.mapper.UserAdminMapper;
import com.sky.result.PageResult;
import com.sky.service.UserAdminService;
import com.sky.vo.UserStatisticsVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserAdminServiceImpl implements UserAdminService {

    @Autowired
    private UserAdminMapper userAdminMapper;

    @Override
    public PageResult pageQuery(UserPageQueryDTO dto) {
        PageHelper.startPage(dto.getPage(), dto.getPageSize());
        Page<User> page = userAdminMapper.pageQuery(dto);
        return new PageResult(page.getTotal(), page.getResult());
    }

    @Override
    public UserStatisticsVO getStatisticsById(Long id) {
        return userAdminMapper.getStatisticsById(id);
    }
}
