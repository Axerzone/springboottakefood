package com.sky.aop;

import com.sky.annotation.AutoFill;
import com.sky.constant.AutoFillConstant;
import com.sky.context.BaseContext;
import com.sky.enumeration.OperationType;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

/*
aop切面类操作步骤：
1.创建切面类
2.在类上添加@Component和@Aspect注解
3.定义一个返回值为void的无参空方法，并在方法上添加@Pointcut注解在注解中编写切入点表达式
4.定义通知方法，在方法上添加对应通知类型的注解如@Before、@Around
5.在通知方法内部编写具体业务逻辑
 */
/*
定义该切面类的目的是解决数据库表中公共字段填充的问题，如CreateUser/Time,UpdateUser/Time,
如果在Insert/update操作时，都会给以上字段赋值，且赋值操作几乎一致，这样就会产生大量重复代码，造成
代码冗余，不利于后期维护，所有将这些公共代码提取出来，用aop的原理来为每一个insert/update操作来
共同赋值，此时需要自定义一个注解@AutoFill标记在mapper层来识别这是什么操作
 */
@Component
@Aspect
public class AutoFillAspect {
    //切入点表达式
    @Pointcut("execution(* com.sky.mapper.*.*(..)) && @annotation(com.sky.annotation.AutoFill)")
    public void autoFillPointCut() {
    }

    @Before("autoFillPointCut()")
    public void autoFill(JoinPoint joinPoint) throws NoSuchMethodException {
        //获取当前被拦截方法的@AutoFill注解中的value值
        //获取方法签名对象
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        //获取方法上的注解
        AutoFill auto = signature.getMethod().getAnnotation(AutoFill.class);
        //获取注解中的value值
        OperationType value = auto.value();

        //获取当前被拦截方法的参数
        Object[] args = joinPoint.getArgs();
        if (args == null || args.length == 0) {
            return;
        }
        Object arg = args[0];
        LocalDateTime now = LocalDateTime.now();
        Long currentId = BaseContext.getCurrentId();

        //根据不同的操作类型来分别设置参数
        if (value == OperationType.INSERT) {
            //根据反射原理来设置方法参数
            try {
                //获取对应的set方法
                Method setCreateTime = arg.getClass().getDeclaredMethod(AutoFillConstant.SET_CREATE_TIME, LocalDateTime.class);
                Method setUpdateTime = arg.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_TIME, LocalDateTime.class);
                Method setCreateUser = arg.getClass().getDeclaredMethod(AutoFillConstant.SET_CREATE_USER, Long.class);
                Method setUpdateUser = arg.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_USER, Long.class);
                //对方法进行赋值
                setCreateTime.invoke(arg,now);
                setUpdateTime.invoke(arg,now);
                setCreateUser.invoke(arg,currentId);
                setUpdateUser.invoke(arg,currentId);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }else if(value==OperationType.UPDATE){
            try {
                //获取对应的set方法
                Method setUpdateTime = arg.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_TIME, LocalDateTime.class);
                Method setUpdateUser = arg.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_USER, Long.class);
                //对方法进行赋值
                setUpdateTime.invoke(arg,now);
                setUpdateUser.invoke(arg,currentId);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
