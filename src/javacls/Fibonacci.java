package javacls;


	import java.util.Scanner;

	public class Fibonacci {
	    public static void main(String[] args) {
	        int n,a=0,b=1,c;

	        Scanner sc=new Scanner(System.in);
	        System.out.println("Enter n:");
	        n=sc.nextInt();

	        System.out.print(a+" "+b+" ");

	        for(int i=3;i<=n;i++){
	            c=a+b;
	            System.out.print(c+" ");
	            a=b;
	            b=c;
	        }
	    }
	}


