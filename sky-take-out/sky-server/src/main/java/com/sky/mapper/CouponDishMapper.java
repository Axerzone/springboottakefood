package com.sky.mapper;

import com.sky.entity.CouponDish;
import org.apache.ibatis.annotations.*;

@Mapper
public interface CouponDishMapper {
    @Insert("<script>" +
            "insert into coupon_dish(coupon_id, dish_id, setmeal_id) values " +
            "<foreach collection='list' item='item' separator=','>" +
            "(#{item.couponId}, #{item.dishId}, #{item.setmealId})" +
            "</foreach>" +
            "</script>")
    void insertBatch(@Param("list") java.util.List<CouponDish> list);

    @Delete("delete from coupon_dish where coupon_id = #{couponId}")
    void deleteByCouponId(Long couponId);

    @Select("select * from coupon_dish where coupon_id = #{couponId}")
    java.util.List<CouponDish> listByCouponId(Long couponId);
}
