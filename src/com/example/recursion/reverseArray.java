package com.example.recursion;

import java.util.Scanner;

public class reverseArray {
	static void reversearr(int[] arr,int start,int size) {
		int temp,end=size;
		if(start<end) {
		temp=arr[start];
		arr[start]=arr[end];
		arr[end]=temp;
		reversearr(arr,start+1,size-1);
		}
	}
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		int[] a=new int[n];
		System.out.println("Enter the values in the array");
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		System.out.println("elements of array");
		for(int k=0;k<n;k++) {
			System.out.println(a[k]);
		}//general method
		/*int temp;
		int i=0,j=n-i-1;
		while(i<j) {
			temp=a[i];
			a[i]=a[n-i-1];
			a[n-i-1]=temp;
			i++;
			j--;
			
		}
		for(int k=0;k<n;k++) {
			System.out.println("elements off reversed array"+ a[k]);
		}*/
		//using recursion
		reversearr(a,0,n-1);
		System.out.println("elements of reversed array");
		for(int k=0;k<n;k++) {
			System.out.println(a[k]);
		}
		sc.close();
	}

}
