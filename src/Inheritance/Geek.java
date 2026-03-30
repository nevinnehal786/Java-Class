package Inheritance;
class vehicle{
	cehicle(){
		System.out.println("this is a vehicle");
	}
}
class Fourwheeler extends vehicle{
	FourWheeler(){
		System.out.println("4 wheeler vehicles");
	}
}
class car extends FourWheeler{
	car(){
		System.out.println("this 4 wheeler vehicle is a car");
	}
}

public class Geek {
	public static void main(String[] args) {
		Car obj=new Car();
	}

}
