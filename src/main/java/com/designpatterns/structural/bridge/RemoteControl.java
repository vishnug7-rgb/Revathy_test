package com.designpatterns.structural.bridge;

public abstract class RemoteControl {
	protected TV tv;

    public RemoteControl(TV tv) {
        this.tv = tv;
    }

    abstract void power();
}


