package com.example.recursion;

import java.util.Scanner;

public class basic {
	public void print(int i, int n) {
		if(i>n) {
          return;
		}
		System.out.println("nandini");
		print(i+1,n);
	}
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		basic b=new basic();
		b.print(1,n);
	}

}
