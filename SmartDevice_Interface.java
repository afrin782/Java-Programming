package com.java.basics;
interface Device {
    void turnOn();
    void turnOff();
}

class SmartBulb implements Device {
    public void turnOn() {
        System.out.println("Smart Bulb is ON");
    }
    public void turnOff() {
        System.out.println("Smart Bulb is OFF");
    }
}

class SmartFan implements Device {
    public void turnOn() {
        System.out.println("Smart Fan is ON");
    }
    public void turnOff() {
        System.out.println("Smart Fan is OFF");
    }
}

class SmartAC implements Device {
    public void turnOn() {
        System.out.println("Smart AC is ON");
    }
    public void turnOff() {
        System.out.println("Smart AC is OFF");
    }
}

public class SmartDevice_Interface {

	public static void main(String[] args) {
		 Device bulb = new SmartBulb();
	        bulb.turnOn();
	        bulb.turnOff();

	        System.out.println();

	        Device fan = new SmartFan();
	        fan.turnOn();
	        fan.turnOff();

	        System.out.println();

	        Device ac = new SmartAC();
	        ac.turnOn();
	        ac.turnOff();
	    }
	}