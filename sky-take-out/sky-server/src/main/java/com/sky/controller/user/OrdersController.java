package com.sky.controller.user;

import com.sky.dto.OrdersPaymentDTO;
import com.sky.dto.OrdersSubmitDTO;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.OrdersService;
import com.sky.vo.OrderPaymentVO;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("userOrderController")
@RequestMapping("/user/order")
@Api(tags = "用户订单相关接口")
@Slf4j
public class OrdersController {
    @Autowired
    private OrdersService ordersService;
    @ApiOperation("用户下单")
    @PostMapping("/submit")
    public Result<OrderSubmitVO> submit(@RequestBody OrdersSubmitDTO ordersSubmitDTO){
       log.info("用户下单：{}",ordersSubmitDTO);
        return Result.success(ordersService.submit(ordersSubmitDTO));
    }
    @ApiOperation("查询历史订单")
    @GetMapping("/historyOrders")
    public Result<PageResult> queryHistoryOrders(Integer page,Integer pagesize,Integer status){
        log.info("查询历史订单：{},{},{}",page,pagesize,status);
       return Result.success(ordersService.queryHistoryOrders(page,pagesize,status));
    }
    @PutMapping("/payment")
    @ApiOperation("订单支付")
    public Result<OrderPaymentVO> payment(@RequestBody OrdersPaymentDTO ordersPaymentDTO) throws Exception {
        log.info("订单支付：{}", ordersPaymentDTO);
        ordersService.paySuccess(ordersPaymentDTO.getOrderNumber());
//        OrderPaymentVO orderPaymentVO = ordersService.payment(ordersPaymentDTO);
        OrderPaymentVO orderPaymentVO = new OrderPaymentVO();
        return Result.success(orderPaymentVO);
    }
    @ApiOperation("查询订单详情")
    @GetMapping("orderDetail/{id}")
    public Result<OrderVO> orderDetail(@PathVariable Long id){
        return Result.success(ordersService.getById(id));
    }
    @ApiOperation("用户取消订单")
    @PutMapping("/cancel/{id}")
    public Result cancelOrder(@PathVariable Long id){
        ordersService.cancelOrder(id);
        return Result.success();
    }
    @ApiOperation("再来一单")
    @PutMapping("/repetition/{id}")
    public Result repetitionOrder(@PathVariable Long id){
        ordersService.repetitionOrder(id);
        return Result.success();
    }
    //TODO：由于没有接入webscokt长连接，所以暂时没有完成
    @ApiOperation("用户催单")
    @GetMapping("/reminder/{id}")
    public Result reminder(@PathVariable Long id){
        ordersService.reminder(id);
        return Result.success();
    }
}
