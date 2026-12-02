package com.taskday9Qs3;

public class Student {

	private int roll;
	private String sname;
	private String course;
	public Student() {
		super();
	}
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	@Override
	public String toString() {
		return "Student [roll=" + roll + ", sname=" + sname + ", course=" + course + "]";
	}
	
	
}
