package com.inheritance;

class Device{
	private String brand;
	private int price;
	
	public void setBrand(String brand) {
		this.brand=brand;
		
	}
	public String getBrand() {
		return brand;
	}
	public void setPrice(int price) {
		this.price=price;
	}
	public int getPrice() {
		return price;
	}
	void displaydetails() {
		System.out.println("brand is:" + brand);
		System.out.println("price is:" + price);
	}
}

class Laptop extends Device{

	int ram;
	String processor;
	void RunIDE() {
		System.out.println("Eclipse IDE is running");
	}
	void compileCode() {
		System.out.println("Java code compiled successfully");
	}
	public void setRam(int ram) {
		this.ram=ram;
		
	}
	public int getRam() {
		return ram;
	}
	public void setprocessor(String processor) {
		this.processor=processor;
		
	}
	public String getprocessor() {
		return processor;
	}
	@Override
	void displaydetails() {
		System.out.println(super.getBrand());
		System.out.println(super.getPrice());
		System.out.println("ram is:"+ ram);
		System.out.println("processor is:"+processor);
		
	}
	
}
class Mobile extends Device{

	String camera;
	int battery;
	void makeCall() {
		System.out.println("Calling..");
		
	}
	void takePhoto() {
		System.out.println("Photo captured successfully");
	}
	public void setCamera(String camera) {
		this.camera=camera;
		
	}
	public String getCamera() {
		return camera;
	}
	public void setBattery(int battery) {
		this.battery=battery;
	}
	public int getBattery() {
		return battery;
	}
	@Override
	void displaydetails() {
		System.out.println("brand is:"+ super.getBrand());
		System.out.println("price is:" + super.getPrice());
		System.out.println("camera is:"+ camera);
		System.out.println("battery is:" +battery);
		
	}
	
}
public class InheritanceVcube {

	public static void main(String[] args) {
		Laptop l =new Laptop();
		Mobile m=new Mobile();
		l.setBrand("hp");
		l.getBrand();
		l.setPrice(80000);
		l.getPrice();
		l.setRam(12);
		l.setprocessor("128");
		l.displaydetails();
		
		m.setBrand("poco");
		m.getBrand();
		m.setPrice(20000);
		m.getPrice();
		m.setBattery(2500);
		m.getBattery();
		m.setCamera("xxx");
		m.getCamera();
		m.displaydetails();
		
		
		

	}

}
