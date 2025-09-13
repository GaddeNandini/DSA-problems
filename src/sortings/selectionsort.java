package sortings;

public class selectionsort {
	//find the smallest number and swap
	public static void main(String[] args) {
		int[] a={46,45,56,74,34,65};
		int n=a.length;
		for (int i=0;i<n-1;i++) {
			int mini=i;
			for(int j=i+1;j<n;j++) {
				if(a[j]<a[mini]) mini=j;
			}
		
		int temp=a[mini];
		a[mini]=a[i];
		a[i]=temp;
	}
       for(int i=0;i<n;i++) {
    	   System.out.print(a[i]+ " ");
       }
	
	
	}
}
