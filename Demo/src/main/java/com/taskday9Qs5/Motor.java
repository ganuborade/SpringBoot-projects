package com.taskday9Qs5;

public class Motor {
	
	private int motorId;
    private String motorType;

    
    public Motor() {
		super();
	}

	public void setMotorId(int motorId) {
        this.motorId = motorId;
    }

    public void setMotorType(String motorType) {
        this.motorType = motorType;
    }

    public void displayMotor() {
        System.out.println("Motor ID   : " + motorId);
        System.out.println("Motor Type : " + motorType);
    }


	
	
	
	

}
