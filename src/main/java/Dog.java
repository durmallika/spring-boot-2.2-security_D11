public class Dog {
	
	String name="tommy";
	int tails=2;
	
	void bark() {
		System.out.println("Dog barks at night!");
	}
	
	public static void main(String[] args) {
		Dog d1 =new Dog();
		d1.bark();
		System.out.println("kuch bhi "+d1.name);
		System.out.println("d1.tails -  "+d1.tails);
		
		System.out.println("_________==========______________");
		
		Dog d2 =new Dog();
		d2.bark();
		System.out.println("d2.name -  "+d2.name);
		System.out.println("d2.tails -  "+d2.tails);
	}
}
