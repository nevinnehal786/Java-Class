package javacls;

public class Array {
	public static void main(String[] args) {


		int arr[]=new int[3];
		arr[0]=40;
		arr[2]=70;
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		//linear search
		int [] a={10,20,7,20,40,50};
		int target =40;
		for(int i=0;i<a.length;i++) {
			if(target==a[i]) {
				System.out.println(i);
				break;
			}
		}
		//count
		int [] b= {10,20,30,40,50,20,30,10};
		int count=0;
		for(int i=0;i<b.length;i++) {
			if(b[i]==10) {
				count++;
			}
		}
		System.out.println("count"+count);
		
		


	}
}

