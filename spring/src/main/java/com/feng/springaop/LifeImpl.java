package com.feng.springaop;

import com.feng.springaop.abstractpkg.Life;
import org.springframework.stereotype.Component;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/4/16
 */
@Component(value = "lifeImpl")
public class LifeImpl implements Life {
    @Override
    public void create() {
        System.out.println("[]--生命创建");
    }

    @Override
    public void wangwang() {
        System.out.println("[]--生命 汪汪汪");
    }

    public void wangwang( String msg ) {
        System.out.println("=========== " + msg);
        create(); wangwang();
        System.out.println("===========");
    }
}
