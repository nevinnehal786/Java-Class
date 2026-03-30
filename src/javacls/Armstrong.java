package javacls;


	import java.util.Scanner;

	public class Armstrong {
	    public static void main(String[] args) {
	        int n,temp,sum=0,d;

	        Scanner sc=new Scanner(System.in);
	        System.out.println("Enter number:");
	        n=sc.nextInt();

	        temp=n;

	        while(n>0){
	            d=n%10;
	            sum=sum+(d*d*d);
	            n=n/10;
	        }

	        if(sum==temp)
	            System.out.println("Armstrong Number");
	        else
	            System.out.println("Not Armstrong");
	    }
	}

