package sortings;

public class bsortwithrecursion {
	public static void bubblesort(int[] arr,int n) {
		if(n==1) return;
		int temp;
		int didswap=0;
		for (int i=0;i<n-1;i++) {
			if(arr[i]>arr[i+1]) {
				temp=arr[i];
				arr[i]=arr[i+1];
				arr[i+1]=temp;
				didswap=1;
			}
		}
		if(didswap==0) return;
		bubblesort(arr,n-1);
	}
	public static void main(String []args) {
		int[] a= {1,2,3,4,5,7};
		int n=a.length;
		bubblesort(a,n);
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
	}

}
