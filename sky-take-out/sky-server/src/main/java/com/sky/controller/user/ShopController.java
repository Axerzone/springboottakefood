package com.sky.controller.user;

import com.sky.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.*;

/*
店铺营业管理
这里不操作mysal，不用将店铺是否营业的数据单独设置一张表存放，而是将数据存放在Redis中。
 */
@RestController("userShopController")
@RequestMapping("/user/shop")
@Api(tags = "店铺营业管理")
@Slf4j
public class ShopController {
    public static final String KEY="SHOP_STATUS";
    @Autowired
    private RedisTemplate redisTemplate;
    @ApiOperation("获取店铺营业状态")
    @GetMapping("/status")
    public Result<Integer> getStatus(){
        Integer shopStatus = (Integer) redisTemplate.opsForValue().get(KEY);
        if(shopStatus==null){
            shopStatus=1;
        }
        log.info("获取的店铺营业状态为：{}",shopStatus==1?"营业中":"打烊");
        return Result.success(shopStatus);
    }
}
