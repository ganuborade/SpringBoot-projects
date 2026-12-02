package com;

public class ABuilder {

	private int a;
	private int b;

	public ABuilder() {

	}

	public int getA() {
		return a;
	}

	public ABuilder setA(int a) {
		this.a = a;
		return this;
	}

	public int getB() {
		return b;
	}

	public ABuilder setB(int b) {
		this.b = b;
		return this;
	}

	@Override
	public String toString() {
		return "ABuilder [a=" + a + ", b=" + b + "]";
	}

	public A build() {

		A a=new A();
		a.setA(this.a);
		a.setB(this.b);
		return a;
	}
}
