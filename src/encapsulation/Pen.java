package encapsulation;

public class Pen {
	//encapsulation is wrapping data and method binds together 
	public static void main(String[] args) {
		Student s=new Student();
		//s.name="mani";
		s.setName="mani";
		//s.age=15;
		s.setAge=15;
		System.out.println(s.getName());
	}

}
