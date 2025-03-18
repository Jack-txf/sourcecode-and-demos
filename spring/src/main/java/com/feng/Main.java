package com.feng;

import com.feng.config.Config01;
import com.feng.obj1.Haha;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(Config01.class);
        Haha h = context.getBean(Haha.class);
        h.say();
    }
}