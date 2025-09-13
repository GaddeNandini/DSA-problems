package sortings;

public class isortwithrec {
	public static void insertionsort(int[] arr,int j,int n) {
		if(j==n) return;
		int i=j;
		while(i>0 && arr[i-1]>arr[i]) {
			int temp=arr[i];
			arr[i]=arr[i-1];
			arr[i-1]=temp;
			i--;
		}
		insertionsort(arr,j+1,n);
	}
	public static void main(String[] args) {
		int[] a= {56,76,34,23,1,4,43};
		int n=a.length;
		insertionsort(a,0,n);
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
	}

}
