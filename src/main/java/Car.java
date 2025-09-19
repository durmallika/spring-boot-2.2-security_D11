
public class Car {
	//private can be accessible with in the class only
	private String color="red";
	private int price=1000;
	
	void start() {
		System.out.println("Car is started");
	}
	
	void run() {
		System.out.println("Car is running");
	}
	
	void horn() {
		System.out.println("Horn please!");
	}
	void print() {
		System.out.println("Price = "+price);
		System.out.println("Color = "+color);
	}
}
