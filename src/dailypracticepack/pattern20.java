package dailypracticepack;

import java.util.Scanner;

public class pattern20 {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		int s=2*(n-1);
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            for(int j=0;j<s;j++){
                System.out.print("  ");
            }
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            s-=2;
            System.out.println();
        }
        s=n-2;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                System.out.print("* ");
            }
            for(int j=0;j<s;j++){
                System.out.print("  ");
            }
            for(int j=0;j<n-1-i;j++){
                System.out.print("* ");
            }
            s+=2;
            System.out.println();

        }
    }

}
