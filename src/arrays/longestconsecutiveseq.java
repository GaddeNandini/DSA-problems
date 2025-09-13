package arrays;

import java.util.Arrays;
import java.util.*;

public class longestconsecutiveseq {
	/*static boolean linearsearch(int a[],int num) {
		for(int i=0;i<a.length;i++) {
			if(a[i]==num) 
				return true;
		}
	    return false;
	}*/
	public static void main(String[] args) {
		int a[]= {2,1,5,4,3,0,1,102,100,101,3,2,1};
		int n=a.length;
		int longest=1;
		/*for(int i=0;i<n;i++) {
			int x=a[i];
			int cnt=1;
			while(linearsearch(a,x+1)==true) {
				x+=1;
				cnt+=1;
			}
			longest=Math.max(longest, cnt);
		}
		System.out.println(longest);

		}*/
		/*optimal approach
		Arrays.sort(a);
		int cnt=0;
		int lastsmaller=Integer.MIN_VALUE;
		for(int i=0;i<n;i++) {
			if(a[i]-1==lastsmaller) {
				cnt+=1;
				lastsmaller=a[i];
			}
			else if(a[i]!=lastsmaller) {
				cnt=1;
				lastsmaller=a[i];
			}
			longest=Math.max(longest, cnt);
		}
		System.out.println(longest);*/
		HashSet<Integer> ans=new HashSet<>();
		for(int i=0;i<n;i++) {
			ans.add(a[i]);
		}
		for(int it:ans) {
			if(!ans.contains(it-1)) {
				int x=it;
				int cnt=1;
				while(ans.contains(x+1)) {
					x=x+1;
					cnt+=1;
				}
				longest=Math.max(cnt, longest);
			}
		}
		System.out.println(longest);
		
	}
		
}
	


