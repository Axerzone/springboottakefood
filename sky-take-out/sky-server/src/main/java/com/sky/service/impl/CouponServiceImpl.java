package com.sky.service.impl;

import com.sky.dto.CouponDTO;
import com.sky.dto.CouponPageQueryDTO;
import com.sky.entity.Coupon;
import com.sky.entity.CouponDish;
import com.sky.mapper.CouponDishMapper;
import com.sky.mapper.CouponMapper;
import com.sky.result.PageResult;
import com.sky.service.CouponService;
import com.sky.vo.CouponVO;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class CouponServiceImpl implements CouponService {

    @Autowired
    private CouponMapper couponMapper;
    @Autowired
    private CouponDishMapper couponDishMapper;

    @Override
    @Transactional
    public void save(CouponDTO dto) {
        Coupon coupon = new Coupon();
        BeanUtils.copyProperties(dto, coupon);
        coupon.setUsedQuantity(0);
        coupon.setStatus(1);
        couponMapper.insert(coupon);
        if (dto.getDishIds() != null || dto.getSetmealIds() != null) {
            saveCouponDish(coupon.getId(), dto.getDishIds(), dto.getSetmealIds());
        }
    }

    @Override
    public PageResult pageQuery(CouponPageQueryDTO dto) {
        PageHelper.startPage(dto.getPage(), dto.getPageSize());
        Page<Coupon> page = couponMapper.pageQuery(dto);
        return new PageResult(page.getTotal(), page.getResult());
    }

    @Override
    public CouponVO getById(Long id) {
        Coupon coupon = couponMapper.getById(id);
        if (coupon == null) return null;
        CouponVO vo = toVO(coupon);
        List<CouponDish> dishList = couponDishMapper.listByCouponId(id);
        if (dishList != null) {
            vo.setDishIds(dishList.stream().map(CouponDish::getDishId).filter(d -> d != null).collect(Collectors.toList()));
            vo.setSetmealIds(dishList.stream().map(CouponDish::getSetmealId).filter(s -> s != null).collect(Collectors.toList()));
        }
        return vo;
    }

    @Override
    @Transactional
    public void update(CouponDTO dto) {
        Coupon coupon = new Coupon();
        BeanUtils.copyProperties(dto, coupon);
        couponMapper.update(coupon);
        couponDishMapper.deleteByCouponId(dto.getId());
        if (dto.getDishIds() != null || dto.getSetmealIds() != null) {
            saveCouponDish(dto.getId(), dto.getDishIds(), dto.getSetmealIds());
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        couponDishMapper.deleteByCouponId(id);
        couponMapper.deleteById(id);
    }

    @Override
    public void startOrStop(Integer status, Long id) {
        Coupon coupon = new Coupon();
        coupon.setId(id);
        coupon.setStatus(status);
        couponMapper.update(coupon);
    }

    @Override
    public List<Coupon> listActive() {
        return couponMapper.listAllActive();
    }

    private void saveCouponDish(Long couponId, List<Long> dishIds, List<Long> setmealIds) {
        List<CouponDish> list = new ArrayList<>();
        if (dishIds != null) {
            for (Long dishId : dishIds) {
                list.add(CouponDish.builder().couponId(couponId).dishId(dishId).build());
            }
        }
        if (setmealIds != null) {
            for (Long setmealId : setmealIds) {
                list.add(CouponDish.builder().couponId(couponId).setmealId(setmealId).build());
            }
        }
        if (!list.isEmpty()) {
            couponDishMapper.insertBatch(list);
        }
    }

    private CouponVO toVO(Coupon c) {
        if (c == null) return null;
        CouponVO vo = new CouponVO();
        BeanUtils.copyProperties(c, vo);
        vo.setTypeName(getTypeName(c.getType()));
        vo.setScopeName(getScopeName(c.getScopeType()));
        return vo;
    }

    private String getTypeName(Integer type) {
        if (type == null) return "";
        switch (type) {
            case 1: return "满减";
            case 2: return "折扣";
            case 3: return "立减";
            default: return "";
        }
    }

    private String getScopeName(Integer scopeType) {
        if (scopeType == null) return "";
        return scopeType == 1 ? "全场" : "指定商品/套餐";
    }
}
