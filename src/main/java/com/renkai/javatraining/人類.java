package com.renkai.javatraining;

/**
 * A simple class used by the object-oriented programming exercise in {@link A7}.
 */
public class 人類 {
    private int vision = 2;
    private int hands = 2;
    private int legs = 2;
    private int mouth = 1;

    void 吃(String name) {
        System.out.println(name + "正在吃東西");
    }

    void 睡(String name) {
        System.out.println(name + "正在睡覺");
    }

    void showField(String name) {
        System.out.println(name + ".視力:" + vision
                + "  手:" + hands
                + "  腳:" + legs
                + "  嘴:" + mouth);
    }

    void setField(int vision, int hands, int legs, int mouth, String name) {
        this.vision = vision;
        this.hands = hands;
        this.legs = legs;
        this.mouth = mouth;
        showField(name);
    }
}
