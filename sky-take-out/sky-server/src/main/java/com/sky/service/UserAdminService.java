package com.sky.service;

import com.sky.dto.UserPageQueryDTO;
import com.sky.result.PageResult;
import com.sky.vo.UserStatisticsVO;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface UserAdminService {
    PageResult pageQuery(UserPageQueryDTO dto);
    UserStatisticsVO getStatisticsById(Long id);
}
