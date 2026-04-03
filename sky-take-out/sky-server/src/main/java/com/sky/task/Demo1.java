package com.sky.task;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;

/*
    spring Task定时器案例,步骤：
    1.导入spring-context依赖
    2.在启动类上加上@EnableScheduling
    3.创建定时任务类
    4.自定义方法，在方法上加上@Scheduled(cron = " ")，注解，并填写对应的属性cron
    注意：定时任务的方法必须是 public 方法且应该是void返回类型，并且不能有参数。
     */
@Slf4j
//@Component
public class Demo1 {
    //定时任务，每隔5秒执行一次
//    @Scheduled(cron = "0/5 * * * * ? ")
    public void executeTask(){
        log.info("定时任务开始执行：{}",new Date());
    }
}
