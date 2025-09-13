package dailypracticepack;

import java.util.Scanner;

public class armstrong {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		int cnt= (int)(Math.log10(n)+1);
		int sum=0;
		int temp=n;
        while(n>0) {
        	 int digit= n%10;
        	 sum=(int) (sum+Math.pow(digit, cnt));
        	 n=n/10;
        	 
        }
        if(sum==temp) {
        	System.out.println(true);
        	
        }
        else {
        	System.out.println(false);
        	
        }
	}
	
}
