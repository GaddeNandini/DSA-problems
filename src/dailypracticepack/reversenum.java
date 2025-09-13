package dailypracticepack;

import java.util.Scanner;

public class reversenum{
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
	    int sign=(n>0)?1:-1;
	    int x=Math.abs(n);
	    int rev=0;
	    while(x>0){
	        int d = x % 10;
	        rev=rev*10+d;
	          x=x/10;
	            
	        }
	    System.out.println(sign*rev);
	}

}
