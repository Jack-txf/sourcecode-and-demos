package com.feng.protect.boot1.pojo;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @Description:
 * @Author: txf
 * @Date: 2025/3/12
 */

public class Goods {
    private String goodsName;
    private AtomicInteger inventory;

    public Goods(String goodsName, AtomicInteger inventory) {
        this.goodsName = goodsName;
        this.inventory = inventory;
    }

    public Goods() {
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public AtomicInteger getInventory() {
        return inventory;
    }

    public void setInventory(AtomicInteger inventory) {
        this.inventory = inventory;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Goods goods = (Goods) o;
        return Objects.equals(goodsName, goods.goodsName) && Objects.equals(inventory, goods.inventory);
    }

    @Override
    public int hashCode() {
        return Objects.hash(goodsName, inventory);
    }

    @Override
    public String toString() {
        return "Goods{" +
                "goodsName='" + goodsName + '\'' +
                ", inventory=" + inventory +
                '}';
    }
}
