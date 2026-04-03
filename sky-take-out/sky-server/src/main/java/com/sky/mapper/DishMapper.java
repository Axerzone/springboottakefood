package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.enumeration.OperationType;
import com.sky.vo.DishVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

@Mapper
public interface DishMapper {

    /**
     * 根据分类id查询菜品数量
     * @param categoryId
     * @return
     */
    @Select("select count(id) from dish where category_id = #{categoryId}")
    Integer countByCategoryId(Long categoryId);
    //新添菜品
    @AutoFill(OperationType.INSERT)
    void insert(Dish dish);
    //分页查询菜品信息
    Page<DishVO> query(DishPageQueryDTO dishPageQueryDTO);
    //删除菜品
    void delect(List<Long> list);
    @AutoFill(OperationType.UPDATE)
    void update(Dish dish);
    //按Id查询菜品
    @Select("select *from dish where id=#{id}")
    Dish getById(Long id);
    List<Dish> list(Dish dish);
    @Select("select d.* from dish d left join setmeal_dish s on d.id = s.dish_id where s.setmeal_id=#{setmealId}")
    List<Dish> getBySetmealId(Long setmealId);
    Integer countByMap(Map map);
}
