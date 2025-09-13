package dailypracticepack;

import java.util.Scanner;

public class pallindromenumber {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		if (n<0){
            System.out.println(false);
        }
        
        else {
        	int temp=n;
            int rev=0;
        	while(n>0){
        		int d=n%10;
        		rev=rev*10+d;
        		n=n/10;

        }   
        System.out.println(rev==temp);
        }

    }

}
