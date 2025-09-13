package sortings;

public class insertionsort {
	public static void main(String [] args) {
		int[] a= {34,5,87,4,86,90,2};
		int n=a.length;
		for(int i=0;i<n;i++) {
			int j=i;
            int temp;
			while(j>0 && a[j-1]>a[j]) {
			    temp=a[j];
			    a[j]=a[j-1];
			    a[j-1]=temp;
			    j--;
			}
		}
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
		
	}

}
