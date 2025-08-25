package com.OOPs.Inheritance.Class;

public class Laptop extends Electronics {

    String keyboard;
    String mouse;

    public Laptop(float screenSize, String processor, long storage, String keyboard, String mouse) {
        super(screenSize, processor, storage);
        this.keyboard = keyboard;
        this.mouse = mouse;
    }

    public String getKeyboard() {
        return keyboard;
    }

    public void setKeyboard(String keyboard) {
        this.keyboard = keyboard;
    }

    public String getMouse() {
        return mouse;
    }

    public void setMouse(String mouse) {
        this.mouse = mouse;
    }
}
