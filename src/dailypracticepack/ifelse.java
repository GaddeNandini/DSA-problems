package dailypracticepack;

import java.util.Scanner;

public class ifelse {
	public static void main(String args[]) {
		System.out.println("enter marks");
		Scanner sc=new Scanner(System.in);
		int marks=sc.nextInt();
		if(marks>=0 & marks<=100) {
		     if(marks>=90) {
		    	 System.out.println("your grade is: A");
		     	}
		     else if(marks>=70) {
		    	 System.out.println("your grade is: B");
		     	}
		     else if(marks>=50) {
		    	 System.out.println("your grade is: c");
		     	}
		     else if(marks>=35) {
		    	 System.out.println("your grade is: D");
		     	}
		     else {
		    	 System.out.println("fail");	
		     }
		}
		else {
			System.out.println("invalid marks");
		}

	}
}
