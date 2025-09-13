package sortings;

public class quicksort {
	static int partition(int[] arr,int low,int high) {
		int pivot=arr[low];
		int i=low;
		int j=high;
	   while(i<j) {
		while(arr[i]<=pivot && i<=high-1) {
			i++;
		}
		while(arr[j]>pivot && j>=low+1) {
			j--;
		}
		if(i<j) {
			int temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
		}
	   }
		int temp=arr[low];
		arr[low]=arr[j];
		arr[j]=temp;
		return j;
	}
	public static void qs(int[] arr,int low,int high) {
		if(low<high) {
			int pindex=partition(arr,low,high);
			qs(arr,low,pindex-1);
			qs(arr,pindex+1,high);
		}
	}
	public static void main(String []args) {
		int[] a= {24,35,45,32,1,6,3};
		int n=a.length;
		qs(a,0,n-1);
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
	}
}


