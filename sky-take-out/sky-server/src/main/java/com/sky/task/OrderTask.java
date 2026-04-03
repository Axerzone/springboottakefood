package com.sky.task;

import com.sky.entity.Orders;
import com.sky.mapper.OrdersMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Slf4j
public class OrderTask {
    @Autowired
    private OrdersMapper ordersMapper;
    //用户下单后未支付，订单一直处于待支付状态
    @Scheduled(cron = "0 * * * * ?")//每分钟触发一次
    public void processTimeOutOrder(){
        log.info("定时处理超时订单：{}", LocalDateTime.now());
        LocalDateTime localDateTime = LocalDateTime.now().minusMinutes(15);
        List<Orders> orders = ordersMapper.getByTimeOut(Orders.PENDING_PAYMENT, localDateTime);
        if (orders!=null&&orders.size()!=0){
            for (Orders order : orders) {
                order.setStatus(Orders.CANCELLED);
                order.setCancelReason("该订单以超时，自动取消该订单");
                order.setCancelTime(LocalDateTime.now());
                ordersMapper.update(order);
            }
        }
    }
    //用户收到商品时，管理员未点击完成按钮，订单一直处于派送中的状态
    @Scheduled(cron = "0 0 1 * * ?")//每天凌晨1点触发一次
    public void processDeliveryOrder(){
        log.info("处理上一个工作日处于派送中的订单：{}",LocalDateTime.now());
        LocalDateTime time = LocalDateTime.now().plusMinutes(-60);
        List<Orders> orders = ordersMapper.getByTimeOut(Orders.DELIVERY_IN_PROGRESS,time);
        if(orders!=null&&orders.size()>0){
            for (Orders order : orders) {
                order.setStatus(Orders.COMPLETED);
                ordersMapper.update(order);
            }
        }
    }
}
