package javacls;

public class ControlFlow {
	public static void main(String[]args) {
		int a = 10;
		int b = 30;
		int c =70;
		if(a>b) {
			System.out.println("a is greater");
		}
		if(a<b) {
			System.out.println("a is lesser");
		}
		// if else execution or example
		if (a<b) {
			System.out.println("a is less than b");
		}
		else {
			System.out.println("a is greater than b");
		}
		//ladder if execution or example
		if(a>b) {
			System.out.println("a is greater");
		}else if(a==b){
			System.out.println("a is equal to b");
		}
		else if (a!=b) {
			System.out.println("a is not equal to b");
		}
		else if (a<b) {
			System.out.println("b is greater than a");
		}
		// for loop example
		for(int d =1;d<11;d=d+2) {
			System.out.println(d);

		}
		int i =0;
		for( ;i<100;i=i+2) {
			System.out.println(i);

		}
		System.out.println("i value:" +i);
		//while loop execution or example
		int j=1;
		while(j<=100) {
			System.out.println(j);
			j++;
		}
		//nested if execution or example
		if(a<b) {
			System.out.println("a is lesser");
		

			if(b<c) {
				System.out.println("b is lesser");
			}
			else {
				System.out.println("a is greater");
				}
		}else {
				System.out.println("b is greater");
			}
		}
}


