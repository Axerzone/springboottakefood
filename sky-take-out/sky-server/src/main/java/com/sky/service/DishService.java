package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface DishService {
    void add_dish(DishDTO dishDTO);

    PageResult query(DishPageQueryDTO dishPageQueryDTO);

    void delete(List<Long> ids);

    void modifyWithFlavor(DishDTO dishDTO);

    DishVO getById(Long id);

    void changeStaatus(Integer status, Long id);
    List<DishVO> listWithFlavor(Dish dish);
    List<Dish> list(Long categoryId);
}
