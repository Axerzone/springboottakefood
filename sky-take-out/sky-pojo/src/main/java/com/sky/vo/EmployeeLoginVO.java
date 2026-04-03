package com.sky.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
/*
返回给前端的实体类，封装了响应给前端的属性值
在类上使用@Builder注解后，Lombok会自动生成一个内部静态的建造者类。
这个建造者类提供了链式调用的方式来设置对象的属性，并最终通过build()方法创建对象。
例如，对于一个包含多个字段的类，Lombok会生成一个对应的建造者类，
该类包含每个字段的setter方法（以链式调用的方式返回建造者自身），以及一个build()方法用于创建对象。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(description = "员工登录返回的数据格式")
public class EmployeeLoginVO implements Serializable {

    @ApiModelProperty("主键值")
    private Long id;

    @ApiModelProperty("用户名")
    private String userName;

    @ApiModelProperty("姓名")
    private String name;

    @ApiModelProperty("jwt令牌")
    private String token;

}
