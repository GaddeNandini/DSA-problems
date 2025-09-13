package dailypracticepack;

import java.util.Scanner;

public class divisors {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		//brute force
		/*for(int i=1;i<=n;i++){
			if(n%i==0){
				System.out.println(i);
		    }
          }*/
		for(int i=1;i<(int)Math.sqrt(n);i++) {
			if(n%i==0) {
				System.out.print(i + " ");
				if(n/i != i) {
					System.out.print(n/i + " ");
					
				}
			}
			
		}
	}
		

}
