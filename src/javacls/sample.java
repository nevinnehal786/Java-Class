package javacls;

public class sample {
	public static void main(String[]args) {
		int a=10;
		int b= a++ + ++a - --a + a-- - a--;
		int c=20;
		int d= 40;
		 c= c++ + d-- - --d + c++ - c--;
		 int e=3^5;
		 int f= 2<<10;
		 System.out.println(f);
		System.out.println(e);
		System.out.println(d);
		System.out.println(c);
		System.out.println(a);
		System.out.println(b);
	}

}