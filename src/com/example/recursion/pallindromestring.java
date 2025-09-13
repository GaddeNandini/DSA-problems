package com.example.recursion;

import java.util.Scanner;

public class pallindromestring {
	public static boolean checkpallindrome(int i ,String s) {
		if(i>s.length()/2) return true;
		if(s.charAt(i)!=s.charAt(s.length()-1)) return false;
		checkpallindrome(i+1,s);
		return true;
		
	}
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
		String n=sc.nextLine();
		n=n.toUpperCase();
		System.out.println(checkpallindrome(0,n));
		//without recursion
		/*int j=n.length()-1;
		for(int i=0;i<=n.length()/2;i++) {
			if(n.charAt(i)==n.charAt(j)) {
				j--;
				if(i==n.length()/2) {
					System.out.println(true);
				}
			}
			else {
				System.out.println(false);
				break;
			}
			
		}*/
	}

}
