package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.constant.PasswordConstant;
import com.sky.constant.StatusConstant;
import com.sky.context.BaseContext;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.dto.PasswordEditDTO;
import com.sky.entity.Employee;
import com.sky.exception.AccountLockedException;
import com.sky.exception.AccountNotFoundException;
import com.sky.exception.PasswordEditFailedException;
import com.sky.exception.PasswordErrorException;
import com.sky.mapper.EmployeeMapper;
import com.sky.result.PageResult;
import com.sky.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    /**
     * 员工登录
     *
     * @param employeeLoginDTO
     * @return
     */
    public Employee login(EmployeeLoginDTO employeeLoginDTO) {
        String username = employeeLoginDTO.getUsername();
        String password = employeeLoginDTO.getPassword();

        //1、根据用户名查询数据库中的数据
        Employee employee = employeeMapper.getByUsername(username);

        //2、处理各种异常情况（用户名不存在、密码不对、账号被锁定）
        if (employee == null) {
            //账号不存在
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }

        //密码比对
        /*先对密码进行MD5加密处理
        DigestUtils:是spring提供的MD5加密算法的工具类
         */
         password = DigestUtils.md5DigestAsHex(password.getBytes());
//         log.info("password={}",password);
        if (!password.equals(employee.getPassword())) {
            //密码错误
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }

        if (employee.getStatus() == StatusConstant.DISABLE) {
            //账号被锁定
            throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
        }

        //3、返回实体对象
        return employee;
    }

    @Override
    public void add(EmployeeDTO employeeDTO) {
        //为了使操作的数据库字段与类中属性值一一对应，这里要将DTO类转化为对应的实体类
        Employee employee = new Employee();
        //利用spring提供的工具类来完成属性拷贝，要保证两个类的属性名一致
        BeanUtils.copyProperties(employeeDTO,employee);
        //设置账号状态
        employee.setStatus(StatusConstant.ENABLE);
        //设置账号密码，并进行加密
        employee.setPassword(DigestUtils.md5DigestAsHex(PasswordConstant.DEFAULT_PASSWORD.getBytes()));
//        employee.setCreateTime(LocalDateTime.now());
//        employee.setUpdateTime(LocalDateTime.now());
//        //设置当前记录的创建人ID和修改人ID,从本地线程中获取
//        employee.setCreateUser(BaseContext.getCurrentId());
//        employee.setUpdateUser(BaseContext.getCurrentId());
        employeeMapper.add(employee);
    }

    @Override
    public PageResult query(EmployeePageQueryDTO employeePageQueryDTO) {
        //开启分页查询
        PageHelper.startPage(employeePageQueryDTO.getPage(),employeePageQueryDTO.getPageSize());
        List<Employee> list = employeeMapper.query(employeePageQueryDTO.getName());
        Page<Employee> pagelist = (Page<Employee>) list;
        PageResult pageResult = new PageResult();
        pageResult.setTotal(pagelist.getTotal());
        pageResult.setRecords(pagelist.getResult());
        return pageResult;
    }

    @Override
    public void change_status(Integer status, Long id) {
        /*为了使sql语句有通用性，这里不单单只传status和id，这里传Employee,可以使其他更新操作
        也可以使用该sql语句。
         */
        Employee employee = Employee.builder().status(status).id(id).build();
        employeeMapper.update(employee);
    }

    @Override
    public Employee query_id(Long id) {
        return employeeMapper.query_id(id);
    }

    @Override
    public void modify(EmployeeDTO employeeDTO) {
        //为了使操作的数据库字段与类中属性值一一对应，这里要将DTO类转化为对应的实体类
        Employee employee = new Employee();
        //利用spring提供的工具类来完成属性拷贝，要保证两个类的属性名一致
        BeanUtils.copyProperties(employeeDTO,employee);
//        employee.setUpdateUser(BaseContext.getCurrentId());
//        employee.setUpdateTime(LocalDateTime.now());
        employeeMapper.update(employee);
    }

    @Override
    public void changePassword(PasswordEditDTO passwordEditDTO) {
        String oldPassword = passwordEditDTO.getOldPassword();
        String newPassword = passwordEditDTO.getNewPassword();
        Employee employee = employeeMapper.query_id(passwordEditDTO.getEmpId());

        if(!DigestUtils.md5DigestAsHex(oldPassword.getBytes()).equals(employee.getPassword())){
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }
        if(oldPassword.equals(newPassword)|| StringUtils.isEmpty(newPassword)){
            throw new PasswordEditFailedException(MessageConstant.PASSWORD_EDIT_FAILED);
        }
        newPassword=DigestUtils.md5DigestAsHex(newPassword.getBytes());
        passwordEditDTO.setNewPassword(newPassword);
        employeeMapper.changePassword(passwordEditDTO);
    }
}
