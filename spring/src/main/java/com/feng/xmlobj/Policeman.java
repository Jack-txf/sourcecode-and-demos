package com.feng.xmlobj;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/14
 */
public class Policeman {
    private String name;
    public Policeman(){
        System.out.println("Policeman 构造函数");
    }

    public Policeman(String name){
        this.name = name;
    }

    public void say() {
        System.out.println(this.name + "报道！");
    }
}
