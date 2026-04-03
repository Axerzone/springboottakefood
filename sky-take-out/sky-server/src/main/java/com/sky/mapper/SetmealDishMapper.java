package com.sky.mapper;

import com.sky.entity.SetmealDish;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SetmealDishMapper {
    List<Long> getSetmealId(List<Long> dishIds);
    void add(List<SetmealDish> setmealDishes);
@Select("select *from setmeal_dish where setmeal_id=#{setmealId}")
    List<SetmealDish> getBySetmealId(Long setmealId);
    void delectBySetmeaIds(List<Long> ids);
    @Delete("delete from setmeal_dish where setmeal_id=#{setmealId}")
    void delectBySetmeaId(Long setmealId);
}
