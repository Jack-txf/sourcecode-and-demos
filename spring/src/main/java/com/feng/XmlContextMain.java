package com.feng;

import com.feng.xmlobj.Policeman;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/14
 */
public class XmlContextMain {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("all-spring.xml");
        Policeman policeman = context.getBean(Policeman.class);
        policeman.say();
    }
}
