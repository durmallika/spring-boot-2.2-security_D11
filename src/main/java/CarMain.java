
public class CarMain {

	public static void main(String[] args) {
		Car car1=new Car();
		Car car2=new Car();
		//car1.color="blue";
		car1.run();
		car1.horn();
		car1.print();
		//I cannot access directly
		//System.out.println(car1.color);
		//System.out.println(car1.price);
		System.out.println("Car2 color");
		//System.out.println(car2.color);
	}

}
