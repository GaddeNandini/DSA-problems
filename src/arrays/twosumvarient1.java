package arrays;
import java.util.*;
public class twosumvarient1 {
	public static void main(String[]args) {
		Map<Integer,Integer> mp=new HashMap<>();
		int[] a= {1,2,1,4,1,1,1,3,2,5,2};
	    int n=a.length;
        int k=8;
         int flag=0;
         /*brute force
        for(int i=0;i<n;i++) {
        	int sum=a[i];
        	for(int j=i+1;j<n;j++) {
        		if(sum+a[j]==k) {
        			flag=1;
        			System.out.print(i);
        			System.out.print(" " +j); 
        			break;
        		}
        	}
        }
        if (flag==0){
         System.out.print("-1,-1");
        }*/
        for(int i=0;i<n;i++) {
        	if(mp.containsKey(k-a[i])) {
        		flag=1;
        		System.out.print(mp.get(k-a[i]));
        		System.out.print(" "+ i);
        	}
        	mp.put(a[i], i);
        	
        }
        if(flag==0) {
        	System.out.println("-1,-1");
        }
	}
}
