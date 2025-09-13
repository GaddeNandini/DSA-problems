package dailypracticepack;

import java.util.Scanner;

public class gcd {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of a");
		int a=sc.nextInt();
		System.out.println("Enter value of b");
		int b=sc.nextInt();
		int gcd=1;
		// brute force is looping until smallest number from 1
		/*for(int i=Math.min(a,b);i>=1;i++) {
			if(a%i==0 & b%i==0) {
			      gcd=i;	
			}
		}
		System.out.println(gcd);*/
		//eucledian algo says gcd(a,b)=gcd(a-b,b) where a>b by simplifing it gcd(a,b)=gcd(a%b,b)
		while(a>0 & b>0) {
			if(a>b) {
				a=a%b;
			}
			else {
				b=b%a;
			}
			if(a==0) {
				System.out.println(b);
			}
			else {
				System.out.println(a);
			}
		}
			
		}
}
