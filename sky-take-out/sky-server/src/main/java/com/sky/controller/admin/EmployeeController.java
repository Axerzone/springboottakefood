package com.sky.controller.admin;

import com.sky.constant.JwtClaimsConstant;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.dto.PasswordEditDTO;
import com.sky.entity.Employee;
import com.sky.properties.JwtProperties;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.EmployeeService;
import com.sky.utils.JwtUtil;
import com.sky.vo.EmployeeLoginVO;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtRun;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.websocket.server.PathParam;
import java.util.HashMap;
import java.util.Map;

/**
 * 员工管理
 */
@RestController
@RequestMapping("/admin/employee")
@Slf4j
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 登录
     *
     * @param employeeLoginDTO
     * @return
     */
    @PostMapping("/login")
    @ApiOperation("员工登录")
    public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
        log.info("员工登录：{}", employeeLoginDTO);

        Employee employee = employeeService.login(employeeLoginDTO);
        //登录成功后，生成jwt令牌
        Map<String, Object> claims = new HashMap<>();
        //保存当前登录员工的ID
        claims.put(JwtClaimsConstant.EMP_ID, employee.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);
        /*
        用lombak中的@Builder注解来创建对象，并添加属性值
         */
        EmployeeLoginVO employeeLoginVO = EmployeeLoginVO.builder()
                .id(employee.getId())
                .userName(employee.getUsername())
                .name(employee.getName())
                .token(token)
                .build();

        return Result.success(employeeLoginVO);
    }

    /**
     * 退出
     *
     * @return
     */
    @PostMapping("/logout")
    @ApiOperation("退出登录")
    public Result<String> logout() {
        return Result.success();
    }
    @PostMapping
    @ApiOperation("新增员工")
    public Result add_emp(@RequestBody EmployeeDTO employeeDTO){
        log.info("新增员工:{}",employeeDTO);
        employeeService.add(employeeDTO);
       return Result.success();
    }
    @GetMapping("/page")
    @ApiOperation("员工分页查询")
    public  Result<PageResult> query(EmployeePageQueryDTO employeePageQueryDTO){
        log.info("员工分页查询{}",employeePageQueryDTO);
       return Result.success(employeeService.query(employeePageQueryDTO));
    }
    @PostMapping("/status/{status}")
    @ApiOperation("员工账号启用/禁用")
    public Result use(@PathVariable Integer status,Long id){
        log.info("员工账号启用禁用:{}",status);
        employeeService.change_status(status,id);
        return Result.success();
    }
    @GetMapping("{id}")
    @ApiOperation("按ID查询员工")
    public Result<Employee> query_id(@PathVariable Long id){
        log.info("id={}",id);
        return Result.success(employeeService.query_id(id));
    }
    @PutMapping
    @ApiOperation("修改员工信息")
    public Result modify(@RequestBody EmployeeDTO employeeDTO){
        log.info("employeeDTo{}",employeeDTO);
        employeeService.modify(employeeDTO);
        return Result.success();
    }
    @PutMapping("/editPassword")
    @ApiOperation("修改员工密码")
    public Result changePassword(@RequestBody PasswordEditDTO passwordEditDTO){
        employeeService.changePassword(passwordEditDTO);
        return Result.success();
    }
}
