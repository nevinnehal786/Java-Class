package abstraction;

public class Lion extends Animal{
Lion(){
	System.out.println("lion called cons");
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
   Animal l=new Lion();
   l.run();
   l.eat();
	}

	@Override
	void eat() {
		// TODO Auto-generated method stub
		System.out.println("lion is eating");
	}

}
