package com.feng.map.juc.objtest;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/29
 */
public class Man extends MofangPeople{
    public static void main(String[] args) {
        Man man = new Man();
        man.eat();
    }

    @Override
    public void create() {
        System.out.println("man 创建生物");
    }
}
