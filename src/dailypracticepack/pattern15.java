package dailypracticepack;

import java.util.Scanner;

public class pattern15 {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		 for (int i=n;i>0;i--){
	            char str='A';
	            for(int j=0;j<i;j++){
	                System.out.print(str + " ");
	                str+=1;
	            }
	            System.out.println();
	        }
	    }

}
