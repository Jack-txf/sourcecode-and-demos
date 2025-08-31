package com.feng;


import com.feng.importCase.Student;
import com.feng.springCaseAnalysis.service.UserService;
import com.feng.springaop.Cat;
import com.feng.springaop.Dog;
import com.feng.springaop.abstractpkg.Life;
import com.feng.springconsdi.A;
import com.feng.springioc.aopobj.AopMan;
import com.feng.springioc.aopobj.AopWoman;
import com.feng.springioc.event.HelloEventPublisher;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
// @ComponentScan("com.feng.springioc") // 循环依赖分析 && IOC分析
@ComponentScan("com.feng.springaop") // spring-aop分析
//@ComponentScan("com.feng.springconsdi") // 构造器注入分析
//@ComponentScan("com.feng.springCaseAnalysis") // spring-- Transactional 结合 自定义 Advice 分析
// @ComponentScan("com.feng.importCase") // @Import注解 && 容器关闭(销毁bean)测试
@EnableAspectJAutoProxy
//@EnableAspectJAutoProxy(proxyTargetClass = true) // cglib
public class Main {
    public static void main(String[] args) {
        // xunhuan();
        aop();
        //constructDi();
        //springCaseAnalysis();
        // importCase();
    }

    private static void importCase() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Main.class);
        Student bean = context.getBean(Student.class);
        for (String name : context.getBeanDefinitionNames()) {
            System.out.println(name);
        }
        System.out.println("========");
        System.out.println(bean);

        context.close(); // 测试关闭
    }

    private static void springCaseAnalysis() {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Main.class);
        UserService userService = context.getBean("userService", UserService.class);
        try {
            userService.insertUser();
        } catch ( Exception e ) {
            System.out.println("【Exception！！！】" + e.getMessage());
        }
    }

    private static void constructDi() {
        ApplicationContext context = new AnnotationConfigApplicationContext(Main.class);
        A a = context.getBean("a", A.class);
        a.test();
    }

    private static void aop() {
        ApplicationContext context = new AnnotationConfigApplicationContext(Main.class);
        Dog dog = context.getBean("dog", Dog.class);
        dog.wangwang();
        dog.noWangwang2();
        System.out.println(dog.getClass().getName());

        // Life impl = context.getBean("lifeImpl", Life.class);
        // impl.wangwang();
        // System.out.println(impl.getClass().getName());
        //
        // Cat cat = context.getBean("cat", Cat.class);
        // cat.miaomiao();
        // System.out.println(cat.getClass().getName());
    }

    private static void xunhuan() {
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
        // HelloEventPublisher publisher = context.getBean("helloEventPublisher", HelloEventPublisher.class);
        // publisher.publishEvent("事件-common");
        // publisher.publishEvent("事件-VIP");
    }
}