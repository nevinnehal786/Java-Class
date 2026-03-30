package encapsulation;
//deer class acquires all the props and behaviour form the parent class dog 
//super class or parent class or base class,child class or sub class or derived class
public class Deer extends Animal{
	public void longjump() {
		System.out.println("long jumping...");
	}
	public void run() {
		super.run();///super leyword used to call parent class function
		System.out.println("deer is running");
	}
	public static void main(String[] args) {
		//we have called the deer class function and animal class function using deer instance(child)
//we can call child and parent function using child instance 
		Deer d=new Deer();
		d.longjump();
		d.run();
		d.longjump();
		//we cannot call the child class function using parent class
		Animal a=new Animal();
		a.run();
		a.jump();
		//single inheritance animal--->deer
		//multileve-naimal-->deer--->wilddeer(animal,deer,wilddeer)
		//heirarchy
	}

}
