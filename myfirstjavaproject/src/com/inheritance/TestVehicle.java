package com.inheritance;

class Vehicle2{
	int speed=50;
	void display() {
		System.out.println(" vehicle speed :" +speed);
	}
	
}
class Car1 extends Vehicle2{
	int speed=100;
	@Override
	void display() {
		System.out.println("speed of the car:" + speed);
	}
}
public class TestVehicle {

	public static void main(String[] args) {
		Vehicle2 v1 =new Car1();
		System.out.println(v1.speed);
		v1.display();
		

	}

}
