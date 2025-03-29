package com.feng.map.juc.objtest;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/29
 */
public abstract class AA implements People{
    @Override
    public void create() {
        System.out.println("AA 创建生命！");
        eat();
    }
}
