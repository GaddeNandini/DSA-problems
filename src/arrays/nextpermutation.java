package arrays;

public class nextpermutation {
	public static void main(String[] args) {
		int a[]= {2,1,5,4,3,0,0};
		int n=a.length;
		int index=-1;
		for(int i=n-2;i>=0;i--) {
			if(a[i]<a[i+1]) {
				index=i;
				break;
			}
		}
		if(index==-1) {
			int low=0,high=n-1;
			while(low<high) {
				int temp=a[low];
				a[low]=a[high];
				a[high]=temp;
				low++;
				high--;
			}
		}
		for(int i=n-1;i>index;i--) {
			if(a[i]>a[index]) {
				int temp=a[i];
				a[i]=a[index];
				a[index]=temp;
				break;
			}
		}
		int low=index+1,high=n-1;
		while(low<high) {
			int temp=a[low];
			a[low]=a[high];
			a[high]=temp;
			low++;
			high--;
		}
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
	}
		
		

}
