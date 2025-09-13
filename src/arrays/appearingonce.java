package arrays;

import java.util.*;

public class appearingonce {
	public static void main(String[] args) {
		int[] a= {2,1,3,2,3,1,4,5,5};
		int n=a.length;
		//brute force
		/*for(int i=0;i<n;i++) {
			int cnt=0;
			for(int j=0;j<n;j++) {
				if(a[j]==a[i]) {
					cnt+=1;
				}
			}
			if(cnt==1) {
				System.out.println(a[i]);
				break;
			}
		}*/
		//better approach using map
		/*Map<Integer,Integer> mp=new HashMap<>();
		for(int i=0;i<n;i++) {
			int value=mp.getOrDefault(a[i], 0);
			mp.put(a[i],value+1);
		}
		for(Map.Entry<Integer,Integer> e:mp.entrySet()) {
			if(e.getValue()==1) {
				
				System.out.println("The number that appear once is:"+ e.getKey() );
			}
		}*/
		//optimal approach using xor the xor of same numbers give 0
		int xor=0;
		for(int i=0;i<n;i++) {
			xor=xor^a[i];
		}
		System.out.println("The number that appear once is:"+ xor );
	}

}
