package Inheritance;


class vehicle{
	Vehicle(){
		System.out.println("this is a vehicle");
	}

}
//subclass
class Car extends Vehicle{
	Car(){
		System.out.println("this vehicle is a car");
	}
}
public class Vehicle {
	public static void main(String[] args) {
		Car obj =new Car();

	}
}
