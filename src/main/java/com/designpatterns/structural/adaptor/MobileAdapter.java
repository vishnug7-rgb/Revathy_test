package com.designpatterns.structural.adaptor;

public class MobileAdapter {
	Charger charger = new Charger();

    void usbCharge() {
        charger.charge();
    }


}
