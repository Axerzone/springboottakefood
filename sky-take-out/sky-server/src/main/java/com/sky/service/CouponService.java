package com.sky.service;

import com.sky.dto.CouponDTO;
import com.sky.dto.CouponPageQueryDTO;
import com.sky.entity.Coupon;
import com.sky.result.PageResult;
import com.sky.vo.CouponVO;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Transactional
public interface CouponService {
    void save(CouponDTO dto);
    PageResult pageQuery(CouponPageQueryDTO dto);
    CouponVO getById(Long id);
    void update(CouponDTO dto);
    void deleteById(Long id);
    void startOrStop(Integer status, Long id);
    List<Coupon> listActive();
}
