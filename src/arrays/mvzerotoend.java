package arrays;

public class mvzerotoend {
	public static void mvzero(int[] arr,int n) {
		int p=-1;
		for(int i=0;i<n;i++) {
			if(arr[i]==0) {
				p=i;
				break;
			}
		}
		if(p==-1)return;
		for(int j=p+1;j<n;j++) {
			if(arr[j]!=0) {
				int temp=arr[j];
				arr[j]=arr[p];
				arr[p]=temp;
				p++;
						
			}
		}
			
	}
	public static void main(String[] args) {
		int[] a= {1,0,2,3,0,5,6,0};
		int n=a.length;
		mvzero(a,n);
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
		
	}

}
