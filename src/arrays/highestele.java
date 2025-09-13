package arrays;

import java.util.Arrays;

public class highestele {
	public static void main(String []args) {
		int[] arr= {23,45,67,32,1,56,78};
		int n=arr.length;
		/*int max=arr[0];
		for(int i=1;i<n;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		System.out.println("max: " +max);*/
		//using sort function
		Arrays.sort(arr);
		System.out.println("max: " +arr[n-1]);
	}

}
