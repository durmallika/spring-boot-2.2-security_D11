
public class Robot {
	String color="white";
	float price=100.2F;
	
	//No argument constructor
	Robot() {
		color="very bad color";
		price =1;
	}
	//Writing more than once constructors inside a class
	//is called constructor overloading
	Robot(String ck , float pk) {
		color= ck;
		price = pk;
	}
	
	void walk() {
		System.out.println("Robot can walk!");
	}
	
	void dance() {
		System.out.println("Robot can dance!");
	}
	
	void info() {
		System.out.println("+++++++++++++++++++++++");
		System.out.println("color = "+color);
		System.out.println("price = "+price);
		System.out.println("========================");
	}
}
