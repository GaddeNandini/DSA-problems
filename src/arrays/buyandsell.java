package arrays;

public class buyandsell {
	public static void main(String[] args) {
		int a[]= {7,1,5,4,3,6,2};
		int n=a.length;
		int min=Integer.MAX_VALUE;
		/*int index=0;
		for(int i=0;i<n;i++) {
			if(a[i]<min) {
				min=a[i];
				index=i;
			}	
		}
		int maxi=Integer.MIN_VALUE;
		for(int i=index+1;i<n;i++) {
			if(a[i]>maxi) {
				maxi=a[i];
				
			}
		}
		System.out.println("the max profit is : " + (maxi-min));*/
		int maxpro=0;
		for(int i=0;i<n;i++) {
			min=Math.min(min,a[i]);
			maxpro=Math.max(maxpro, a[i]-min);
		}
		System.out.println("the max profit is : " + maxpro);
	}
}
