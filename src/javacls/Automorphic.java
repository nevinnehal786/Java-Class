package javacls;


	import java.util.Scanner;

	public class Automorphic {
	    public static void main(String[] args) {
	        int n,sq;

	        Scanner sc=new Scanner(System.in);
	        System.out.println("Enter number:");
	        n=sc.nextInt();

	        sq=n*n;

	        if(sq%10==n%10)
	            System.out.println("Automorphic Number");
	        else
	            System.out.println("Not Automorphic");
	    }
	}


