package javacls;

public class Exercise {
	public static void main(String[]args) {
		int a= 30;
		int b = 40;
		int c=60;
		c=a;
		a=b;
		b=c;
		System.out.println(a);
		System.out.println(b);
		//leap year
		int year = 2005;
		{
			if(year%4==0 )
				System.out.println("leap year");
			else
				System.out.println("not leap year");
		}
		//odd or even
		{int d=20;
		if(d%2==0)
			System.out.println("even");
		else
			System.out.println("odd");
		}
		//largest two numbers
		{
			int e=50;
			int f=60;
			if(e>f)
				System.out.println(e);
			else
				System.out.println(f);
		}
		//simple intrest
		{
			float p=55;
			float q=60;
			float t=80;
			float si=(p*q*t)/100;
			System.out.println(si);
		}
		//area of circle
		{
			double r=25;
			double area =3.14*r*r;
			System.out.println(area);
		}
		//swap without third variable
		{
			int g=80;
			int h=56;
			g=g+h;
			h=g-h;
			g=g-h;
			System.out.println(g);
			System.out.println(h);
		}
		//mulitplication table
		{
			int n=2;
			for(int i=1;i<=10;i++)
				System.out.println(n*i);

		}
		// sum of digit
		{
			int k= 45;
			int sum =0;
			while(k>0) {
				sum = sum+k%10;
				k=k/10;
			}
			System.out.println(sum);
		}
			 
	}
}


