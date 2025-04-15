package com.feng;


import com.feng.myspring.aopobj.AopHusband;
import com.feng.myspring.aopobj.AopMan;
import com.feng.myspring.aopobj.AopWoman;
import com.feng.myspring.event.HelloEventPublisher;
import com.feng.myspring.obj1.Hansband;
import com.feng.myspring.obj1.fs.Dog;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan("com.feng.myspring")
@EnableAspectJAutoProxy()
//@EnableAspectJAutoProxy(proxyTargetClass = true)
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(Main.class);

        // ①无Aop循环依赖
        //Hansband h = context.getBean(Hansband.class);
        //h.say();

        //System.out.println(context.getBean("dog", Dog.class).toString());

        // ②有Aop循环依赖
        AopMan husband = context.getBean("husband", AopMan.class);
        AopWoman wife = context.getBean("wife", AopWoman.class);

        wife.aopWomanSay();

        System.out.println(husband.getClass());
        System.out.println(wife.getClass());

        // 事件
        HelloEventPublisher publisher = context.getBean("helloEventPublisher", HelloEventPublisher.class);
        publisher.publishEvent("事件-common");
        publisher.publishEvent("事件-VIP");
    }
}