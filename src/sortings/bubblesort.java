package sortings;

public class bubblesort {
	public static void main(String [] args) {
		//push the max element to the end by adjacent swaping
		int[] a={45,56,78,35,42};
		int n=a.length;
		int didswap=0;
		//incase if no swaps happend in first iteration then it is already sorted so break the loop so tc become o(n)
		for (int i=n-1;i>=0;i--) {
			for(int j=0;j<i;j++) {
				if(a[j]>a[j+1]) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
					didswap=1;
				}
			}
			if(didswap==0) {
				break;
			}
		}
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
	}

}
