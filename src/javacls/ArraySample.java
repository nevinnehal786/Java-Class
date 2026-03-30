package javacls;

public class ArraySample {
	public static void main(String[] args) {
		int arr[]= {10,20,5,8,15};
		int max= arr[0];
		int min=arr[0];
		for (int i=1;i<arr.length;i++) {
			if(arr[i]>max)
			max=arr[i];
			if(arr[i]<min)
			min=arr[i];
		}
			System.out.println("maximun:"+ max);
			System.out.println("minimum:"+ min);
			//reverse array
			int a[]= {1,2,3,4,5};
			for(int i=a.length-1;i>=0;i--) {
				System.out.println(a[i]+ " ");
			}
			System.out.println("########");
		//sort array
			int b[]= {8,9,7,4,5,6,2};
			for(int i=0;i<b.length;i++) {
				for(int j=i+1;j<b.length;j++) {
					if(b[i]>b[j]) {
						int temp =b[i];
						b[i]=b[j];
						b[j]=temp;
					}
				}
			}
			for(int i:b)
				System.out.println(i+" ");
			//search element
			int c[]= {10,20,30,40,50};
			int key=30;
			boolean found=false;
			for(int i=0;i<c.length;i++) {
				if(c[i]==key) {
					System.out.println("element found at index"+i);
				found=true;
				break;
			}
	}
	if(!found)
		System.out.println("element not found");
		//duplicate element
	int d[]= {1,2,3,4,5,5};
	for(int i=0;i<d.length;i++) {
		for(int j=i+1;j<d.length;j++) {
			if(d[i]==d[j]) {
				System.out.println("duplicate:"+d[j]);
			}
		}
	}
	//merge two arrays
	int e[]= {1,2,3};
	int f[]= {4,5,6};
	int g[]=new int[e.length + f.length];
	for(int i=0;i<e.length;i++) {
		g[i]=e[i];
		for (int j=0;j<f.length;j++) {
			g[e.length+i]=f[i];
			for(int u:g)
				System.out.println(i+" ");
		}
	
	}
	//rotate aray
	int h[]= {1,2,3,4,5};
	int temp=h[0];
	for(int i=0;i<h.length;i++) {
		h[i]=h[i+1];
	}
	arr[h.length-1]=temp;
	for(int i:arr)
		System.out.println(i+" ");
				
	}
			
	}

