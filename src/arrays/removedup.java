package arrays;

import java.util.HashSet;

public class removedup {
	//problem statement:
	//Given an integer array sorted in non-decreasing order, remove the duplicates in place such that each unique 
	//element appears only once. The relative order of the elements should be kept the same.
	public static void main(String []args) {
		HashSet<Integer> s=new HashSet<>();
		int[] arr= {1,2,2,3,3,5,6,7};
		int n=arr.length;
		/* brute force is using set copying into set then replacing first k places with unique elements
		for(int i=0;i<n;i++) {
			s.add(arr[i]);
				
			}
		int k=s.size();
		int j=0;
			for(int x :s) {
				arr[j++]=x;
		}
			System.out.print(k+" elements are unique and modified array after bringing unique elements to front ");
			for(int i=0;i<n;i++) {
				System.out.print(arr[i]+ " ");
					
				}*/
		int j=0;
		for(int i=1;i<n;i++) {
			if(arr[j]!=arr[i]) {
			    j+=1;
				arr[j]=arr[i];
			}
		}
		System.out.print(j+1 +" elements are unique and modified array after bringing unique elements to front ");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+ " ");
	}
}
}
