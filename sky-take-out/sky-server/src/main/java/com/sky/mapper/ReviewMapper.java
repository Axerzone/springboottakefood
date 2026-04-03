package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.annotation.AutoFill;
import com.sky.enumeration.OperationType;
import com.sky.dto.ReviewPageQueryDTO;
import com.sky.entity.Review;
import com.sky.vo.ReviewVO;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface ReviewMapper {
    @AutoFill(OperationType.INSERT)
    @Insert("insert into review(user_id, order_id, dish_id, score, content, images, status, create_time, update_time, create_user, update_user)" +
            " values(#{userId}, #{orderId}, #{dishId}, #{score}, #{content}, #{images}, #{status}, #{createTime}, #{updateTime}, #{createUser}, #{updateUser})")
    void insert(Review review);

    Page<ReviewVO> pageQuery(ReviewPageQueryDTO dto);

    @Select("select * from review where id = #{id}")
    Review getById(Long id);

    @AutoFill(OperationType.UPDATE)
    void update(Review review);

    @Select("select * from review where user_id = #{userId} order by create_time desc")
    List<Review> listByUserId(Long userId);

    @Select("select * from review where order_id = #{orderId}")
    List<Review> listByOrderId(Long orderId);
}
