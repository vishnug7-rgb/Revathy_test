package com.designpatterns.structural.bridge;

public class BridgeMain {
	public static void main(String[] args) {

        TV sony = new SonyTV();

        RemoteControl remote =
                new BasicRemote(sony);

        remote.power();
    }

}
