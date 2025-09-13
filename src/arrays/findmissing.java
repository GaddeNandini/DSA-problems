package arrays;

public class findmissing {
	public static void main(String[] args) {
		/*if the array is sorted this approach works
		 * you can use two loops to find that number if not sorted
		int[] a= {1,2,4,5,6,7};
		int n=a.length;
		for(int j=0;j<n;j++) {
			if(a[j]!=j+1) {
				int ans=j+1;
				System.out.println("the missing number is :"+ans);
				break;
			}
		}*/
		//optimal approach
		int[] a= {5,2,0,1,6,4};
		int n=a.length;
		int s1=(n*(n+1))/2;
		int s2=0;
		for(int i=0;i<n;i++) {
			s2=s2+a[i];
		}
		System.out.println("the missing number is :"+(s1-s2));
	}

}
