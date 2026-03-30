
public class Star {
	public static void main(String[] args) {


		for (int i=1;i<=5;i++){
			for(int j=1;j<=5;j++) {
				if(i==1||i==5||j==1|j==5) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}

			}
			System.out.println();
		}
		//number increasing triangle
		for (int i=1;i<=6;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}
		//number triangle
		for (int i=1;i<=7;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		//number increasing reverse 
		for(int i=4;i>=1;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		//left half pyramid
		for(int i=1;i<=5;i++) {
			for(int k=4;k>=i;k--) {
				System.out.print(" ");
			}
			for (int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		//number changing pyramid
		int num=1;
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(num+"");
				num++;
			}
			System.out.println();
		}
		//zero one triangle
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++) {
				if((i+j)%2==0)
					System.out.print("1 ");
				else
					System.out.print("0 ");
			}
			System.out.println();
		}
		//palindrome
		for(int i=1;i<=4;i++) {
			for(int j=i;j>=1;j--) 
				System.out.print(j+" ");
			for(int j=2;j<=i;j++)
				System.out.print(j+" ");
			System.out.println();
		}
		//rhombus
		int n=4;
		for(int i=1;i<=n;i++){
			for(int j=1;j<=n-i;j++)
				System.out.print(" ");
			for(int j=1;j<=n;j++)
				System.out.print("* ");
			System.out.println();
		}
		//diamond patter
		int m=3;
		for(int i=1;i<=m;i++){
			for(int j=i;j<m;j++) System.out.print(" ");
			for(int j=1;j<=2*i-1;j++) System.out.print("*");
			System.out.println();
		}
		for(int i=n-1;i>=1;i--){
			for(int j=n;j>i;j--) System.out.print(" ");
			for(int j=1;j<=2*i-1;j++) System.out.print("*");
			System.out.println();
		}
		//butterfly
		int o=4;

		for(int i=1;i<=o;i++){
			for(int j=1;j<=i;j++) System.out.print("*");
			for(int j=1;j<=2*(o-i);j++) System.out.print(" ");
			for(int j=1;j<=i;j++) System.out.print("*");
			System.out.println();
		}

		for(int i=o;i>=1;i--){
			for(int j=1;j<=i;j++) System.out.print("*");
			for(int j=1;j<=2*(o-i);j++) System.out.print(" ");
			for(int j=1;j<=i;j++) System.out.print("*");
			System.out.println();
		}
		//triangle star
		int p=4;
		for(int i=1;i<=p;i++){
			for(int j=p;j>i;j--)
				System.out.print(" ");
			for(int j=1;j<=i;j++)
				System.out.print("* ");
			System.out.println();
		}
		//reverse triangle
		int q=4;

		for(int i=1;i<=q;i++){
			for(int j=i;j<=q;j++)
				System.out.print(j+" ");
			System.out.println();
		}
		//mirror image triangle
		int r=4;

		for(int i=1;i<=r;i++){
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			for(int j=i;j<=r;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		for(int i=r-1;i>=1;i--)
		{
			for(int j=1;j<i;j++)
			{
				System.out.print(" ");
			}
			for(int j=i;j<=r;j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
		//hollow triangle
		int s=4;
		for(int i=1;i<=s;i++) {
			for(int j=1;j<=i;j++) {
				if(i==1||i==s||j==1||j==i)
					System.out.print("*");
				else
					System.out.print("");
			}
			System.out.println();
		}





	}
}


