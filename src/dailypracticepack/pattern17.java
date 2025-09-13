package dailypracticepack;

import java.util.Scanner;

public class pattern17 {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		for(int i=0;i<n;i++){
	           char str='A';
	           for(int j=0;j<n-i-1;j++){
	               System.out.print("  ");
	           }
	           int bp=(2*i+1)/2;
	           for(int j=0;j<2*i+1;j++){
	               System.out.print(str + " ");
	               if(j<bp){
	                   str+=1;
	               }
	               else{
	                   str-=1;
	               }

	           }
	           System.out.println();
	       }
	}

}
