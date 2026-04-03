package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.GoodsSalesDTO;
import com.sky.dto.OrdersPageQueryDTO;
import com.sky.entity.Orders;
import com.sky.vo.OrderVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface OrdersMapper {

    void add(Orders orders);

    @Select("select * from orders where number = #{orderNumber}")
    Orders getByNumber(String orderNumber);

    void update(Orders orders);
    @Select("select *from orders where status=#{status} and order_time<#{localDateTime}")
    List<Orders> getByTimeOut(Integer status, LocalDateTime localDateTime);

    Page<Orders> queryHistoryOrders(OrdersPageQueryDTO ordersPageQueryDTO);
    @Select("select *from orders where id=#{id}")
    Orders getById(Long id);
    @Select("select count(1) from orders where status=#{status}")
    Integer StatusState(Integer status);
    Double SumByMap(Map map);
    Integer countByMap(Map map);
    List<GoodsSalesDTO> getSaleTop10(LocalDateTime begin,LocalDateTime end);
}
