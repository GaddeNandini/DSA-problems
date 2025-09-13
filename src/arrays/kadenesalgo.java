package arrays;

public class kadenesalgo {
	public static void main(String[] args) {
		int[] a= {1,-3,5,4,-2,-1,1,3,0};
		int n=a.length;
		int sum=0;
		int maxi=Integer.MIN_VALUE;
		int start=0;
		int ansst=-1,ansend=-1;
		/* brute force
		 for(int i=0;i<n;i++) {
			sum=0;
			for (int j=i;j<n;j++) {
				sum=sum+a[j];
				maxi=Math.max(maxi,sum);
			}
		}
		System.out.println("The max sum is: "+ maxi);*/
		for(int i=0;i<n;i++) {
			sum=sum+a[i];
			
			if(sum>maxi) {
				maxi=sum;
				ansst=start;
				ansend=i;
			}
			if(sum<0) {
				sum=0;
				start=i+1;
			}
		}
		System.out.println("The max sum is: "+ maxi +"and subarray"+ ansst +"," + ansend);
	}

}
