package com.designpatterns.structural.bridge;

public class BasicRemote 
	extends RemoteControl {

	    public BasicRemote(TV tv) {
	        super(tv);
	    }

	    @Override
	    void power() {
	        tv.on();
	    }

}
