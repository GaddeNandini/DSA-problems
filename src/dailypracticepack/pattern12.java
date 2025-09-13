package dailypracticepack;

import java.util.Scanner;

public class pattern12 {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		int s=n;
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(j+1);
                System.out.print(" ");
            }
            for(int j=0;j<(2*(s-1))+1;j++){
                System.out.print(" ");
            }
            System.out.print(" ");
            for(int j=i;j>=0;j--){
                System.out.print(j+1 +" ");
            }
            
            s-=2;
        System.out.println();
        }
	}

}
