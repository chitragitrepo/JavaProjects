package com.polymorphism;

public abstract class Animal {
    private String minSpeed;

    public abstract void eat();
    public abstract void run();
    public String getMinSpeed() {
        return minSpeed;
    }

    public void setMinSpeed(String minSpeed) {
        this.minSpeed = minSpeed;
    }
}
