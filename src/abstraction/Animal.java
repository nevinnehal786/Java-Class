package abstraction;

public abstract class Animal extends WilDAnimal{
	Animal(){
		System.out.println("animal called");
	}
	static void add() {
		
	}
	public void run() {
		System.out.println("animal sleeping");
	}
	abstract void eat();

}
