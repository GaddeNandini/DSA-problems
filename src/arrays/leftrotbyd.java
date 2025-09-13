package arrays;

import java.util.Scanner;

public class leftrotbyd {
	static void reverse(int[] arr,int st,int end) {
		while(st<=end) {
			int temp=arr[st];
			arr[st]=arr[end];
			arr[end]=temp;
			st++;
			end--;
		}
	}
	public static void main(String[] args) {
		int[] a= {1,2,3,4,5,6,7,8};
		int n=a.length;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the value of d");
		int d=sc.nextInt();
		d=d%n;
		/*this approach uses temp array to reduce that we use reversal approach
		int[] temp=new int[d];
		for(int i=0;i<d;i++) {
			temp[i]=a[i];
		}
		for(int i=0;i<n-d;i++) {
			a[i]=a[i+d];
		}
		for(int i=n-d;i<n;i++) {
			a[i]=temp[i-n+d];
		}
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}*/
		reverse(a,0,n-d-1);
		reverse(a,n-d,n-1);
		reverse(a,0,n-1);
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
		
	}

}
