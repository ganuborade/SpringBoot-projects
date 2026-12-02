package com.taskday9Qs5;

public class ToyCar {

	private int toyCarId;
	private String toycarBrand;
	private Motor motor;
	
	public ToyCar() {
		super();
	}
	public void setToyCarId(int toyCarId) {
        this.toyCarId = toyCarId;
    }

    public void setToyCarBrand(String toyCarBrand) {
        this.toycarBrand = toyCarBrand;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }

    public void display() {
        System.out.println("ToyCar ID    : " + toyCarId);
        System.out.println("ToyCar Brand : " + toycarBrand);
        System.out.println("Motor Details:");
        motor.displayMotor();
    }
	
	
}
