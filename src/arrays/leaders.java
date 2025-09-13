package arrays;

import java.util.*;

public class leaders {
	public static void main(String[] args) {
		int a[]= {2,1,5,4,3,0,0};
		int n=a.length;
		ArrayList<Integer> ans=new ArrayList<>();
		int max=a[n-1];
		ans.add(max);
		for(int i=n-2;i>=0;i--) {
			if(a[i]>max) {
				ans.add(a[i]);
				max=a[i];
			}
		}
		System.out.print(ans);
	}

}
