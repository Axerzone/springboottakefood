package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.enumeration.OperationType;
import com.sky.dto.CouponPageQueryDTO;
import com.sky.entity.Coupon;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface CouponMapper {
    @AutoFill(OperationType.INSERT)
    @Insert("insert into coupon(name, type, threshold_amount, discount_value, max_discount, valid_from, valid_until, " +
            "total_quantity, used_quantity, per_user_limit, scope_type, status, create_time, update_time, create_user, update_user) " +
            "values(#{name}, #{type}, #{thresholdAmount}, #{discountValue}, #{maxDiscount}, #{validFrom}, #{validUntil}, " +
            "#{totalQuantity}, #{usedQuantity}, #{perUserLimit}, #{scopeType}, #{status}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Coupon coupon);

    Page<Coupon> pageQuery(CouponPageQueryDTO dto);

    @Select("select * from coupon where id = #{id}")
    Coupon getById(Long id);

    @AutoFill(OperationType.UPDATE)
    void update(Coupon coupon);

    @Delete("delete from coupon where id = #{id}")
    void deleteById(Long id);

    @Select("select * from coupon where status = 1 and valid_from <= now() and valid_until >= now() " +
            "and total_quantity > used_quantity order by type asc, create_time desc")
    List<Coupon> listAvailable();

    @Select("select * from coupon where status = 1 and valid_from <= now() and valid_until >= now()")
    List<Coupon> listAllActive();
}
