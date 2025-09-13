package dailypracticepack;

import java.util.Scanner;

public class pattern11 {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter value of n");
		int n=sc.nextInt();
		for (int i=0;i<n;i++){
            if(i%2==0){
                for(int j=0;j<=i;j++){
                    if(j%2==0){
                        System.out.print("1 ");
                    }
                    else{
                        System.out.print("0 ");
                    }
                }
            }
            else{
                for(int j=0;j<=i;j++){
                    if(j%2==0){
                        System.out.print("0 ");
                    }
                    else{
                        System.out.print("1 ");
                    }
                }
            }
            System.out.println();
        }

	}
}
