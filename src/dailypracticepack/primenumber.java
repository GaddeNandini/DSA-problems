package dailypracticepack;

import java.util.Scanner;

public class primenumber {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		int cnt=0;
		//optimal approach
		for(int i=1;i<Math.sqrt(n);i++) {
			if(n%i==0) {
				cnt=cnt+1;
				if(n/i !=i) {
					cnt=cnt+1;
				}
			}
			
		}
		System.out.println((cnt>2)?false:true);
			
		}

}
