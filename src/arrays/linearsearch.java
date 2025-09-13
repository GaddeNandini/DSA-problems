package arrays;

import java.util.Scanner;

public class linearsearch {
	static int ls(int[] arr,int n,int k) {
		for(int i=0;i<n;i++) {
			if(arr[i]==k) {
				return i;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		int[] a= {12,3,4,5,78,93,45};
		int n=a.length;
		System.out.println("Enter the value to be searched");
		Scanner sc=new Scanner(System.in);
		int k=sc.nextInt();
		System.out.println(ls(a,n,k));
	}

}
