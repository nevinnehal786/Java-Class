package javacls;

	import java.util.Scanner;

	public class SumDigits {
	    public static void main(String[] args) {
	        int n,sum=0,d;

	        Scanner sc=new Scanner(System.in);
	        System.out.println("Enter number:");
	        n=sc.nextInt();

	        while(n>0){
	            d=n%10;
	            sum=sum+d;
	            n=n/10;
	        }

	        System.out.println("Sum = "+sum);
	    }
	}


