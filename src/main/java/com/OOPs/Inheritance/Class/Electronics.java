package com.OOPs.Inheritance.Class;

public class Electronics {
    float screenSize;
    String Processor;
    float clockSpeed;
    long storage;

    public Electronics(float screenSize, String processor, long storage) {
        this.screenSize = screenSize;
        Processor = processor;
        this.storage = storage;
    }
    public float getScreenSize() {
        return screenSize;
    }
    public void setScreenSize(float screenSize) {
        this.screenSize = screenSize;
    }
    public String getProcessor() {
        return Processor;
    }
    public void setProcessor(String processor) {
        Processor = processor;
    }
    public long getStorage() {
        return storage;
    }
    public void setStorage(long storage) {
        this.storage = storage;
    }

}
