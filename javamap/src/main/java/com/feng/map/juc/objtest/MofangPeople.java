package com.feng.map.juc.objtest;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/29
 */
// 抽象类可以不必重写所有抽象方法, 因为抽象类允许抽象方法的存在
public abstract class MofangPeople implements People{
    @Override
    public void eat() {
        create();
        System.out.println("仿生人吃东西");
    }
}
