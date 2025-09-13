package dailypracticepack;

import java.util.Scanner;

public class pattern5 {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
        for (int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print("* ");
                
            }
            System.out.println();
        }
    }

}
