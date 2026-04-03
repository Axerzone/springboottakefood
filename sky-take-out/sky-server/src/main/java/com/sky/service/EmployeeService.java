package com.sky.service;

import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.dto.PasswordEditDTO;
import com.sky.entity.Employee;
import com.sky.result.PageResult;
import org.springframework.transaction.annotation.Transactional;

@Transactional
public interface EmployeeService {

    /**
     * 员工登录
     * @param employeeLoginDTO
     * @return
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);
    void add(EmployeeDTO employeeDTO);
    PageResult query(EmployeePageQueryDTO employeePageQueryDTO);
    void change_status(Integer status,Long id);
    Employee query_id(Long id);

    void modify(EmployeeDTO employeeDTO);

    void changePassword(PasswordEditDTO passwordEditDTO);
}
