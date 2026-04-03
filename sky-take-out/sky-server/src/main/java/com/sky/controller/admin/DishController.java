package com.sky.controller.admin;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.DishService;
import com.sky.vo.DishVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

/*清理缓存：
如果将菜品数据存放到缓存中，而管理端对菜品信息进行修改时，数据是无法同步到客户端的，因为客户端的数据
是在redis缓存中获取，不是在数据库中获取,所以在进行一些非查询操作时，要及时清理缓存中对应的数据。
 */
@RestController
@RequestMapping("/admin/dish")
@Api(tags = "菜品相关接口")
@Slf4j
public class DishController {
    @Autowired
    private DishService dishService;
    @Autowired
    private RedisTemplate redisTemplate;
    @ApiOperation("新增菜品")
    @PostMapping
    public Result add_dish(@RequestBody DishDTO dishDTO){
        log.info("新增菜品：{}",dishDTO);
        dishService.add_dish(dishDTO);
        //清理缓存数据
        String key="dish_"+dishDTO.getCategoryId();
        redisTemplate.delete(key);
        return Result.success();
    }
    @ApiOperation("菜品分页查询")
    @GetMapping("/page")
    public Result<PageResult> query(DishPageQueryDTO dishPageQueryDTO){
        log.info("菜品分页查询：{}",dishPageQueryDTO);
        return Result.success(dishService.query(dishPageQueryDTO));
    }
    /*
    这里@RequestParam注解可以将前端传输过来的String类型的ids（1，2，3）自动转化为List<Long>
     */
    @ApiOperation("批量删除菜品")
    @DeleteMapping
    public Result delete(@RequestParam List<Long> ids){
        log.info("删除菜品：{}",ids);
        dishService.delete(ids);
        /*由于批量删除菜品可能会删除不同categoryId分类下的菜品，此时不好一一获取categoryId
        所以删除所有以dish_开头的key
         */
        delectRedis("dish_*");
        return Result.success();
    }
    @ApiOperation("按Id查询菜品信息")
    @GetMapping("/{id}")
    public Result<DishVO> getById(@PathVariable Long id){
        log.info("按Id查询菜品：{}",id);
        return Result.success(dishService.getById(id));
    }
    @ApiOperation("修改菜品信息")
    @PutMapping
    public Result modify(@RequestBody DishDTO dishDTO){
        log.info("修改菜品信息：{}",dishDTO);
        dishService.modifyWithFlavor(dishDTO);
        /*
        修改操作，如果是普通修改则直接删，但如果涉及修改菜品分类，此时便要获取分类Id,过于复杂，
        所有删除所有以dish_开头的key
         */
        delectRedis("dish_*");
        return Result.success();
    }
    @ApiOperation("菜品的起售/停售")
    @PostMapping("/status/{status}")
    public Result changeStatus(@PathVariable Integer status,Long id){
        dishService.changeStaatus(status,id);
        delectRedis("dish_*");
        return Result.success();
    }
    @GetMapping("/list")
    @ApiOperation("根据分类id查询菜品")
    public Result<List<Dish>> list(Long categoryId){
        log.info("分类@@@@@@@@@@@@@@@categoryId={}",categoryId);
        List<Dish> list = dishService.list(categoryId);
        return Result.success(list);
    }
    //批量删除redis缓存数据
    public void delectRedis(String pattern){
        Set keys = redisTemplate.keys(pattern);
        redisTemplate.delete(keys);
    }
}
