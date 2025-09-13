package arrays;
import java.util.*;

public class subarraywithsumk {
	//Given an array and a sum k, we need to print the length of the longest subarray that sums to k.
	public static void main(String []args) {
		int[] a= {1,2,1,4,1,1,1,3,2,5,2};
	    int n=a.length;
	    int k=5;
	    /*int maxlen=0;
	    Map<Long,Integer> mp=new HashMap<>();
	    long sum=0;
	    for(int i=0;i<n;i++) {
	    	sum=sum+a[i];
	    	if(sum==k) {
	    		maxlen=Math.max(maxlen,i+1);
	    	}
	    	long rem=sum-k;
	    	if(mp.containsKey(rem)) {
	    		int len=i-mp.get(rem);
	    		maxlen=Math.max(maxlen, len);
	    	}
	    	if(!mp.containsKey(sum)) {
	           mp.put(sum, i);
	    	}
	    }
	    System.out.println("the length of longest subarray with sum "+k+" is "+ maxlen);*/
	    int right=0,left=0,sum=a[0],len=0;
	    while(right<n) {
	    	while(left<=right && sum>k) {
	    		sum=sum-a[left];
	    		left++;
	    	}
	    	if(sum==k) {
	    		len=Math.max(len,right-left+1);
	    	}
	    	right++;
	    	if(right<n) sum=sum+a[right];
	    }
	    System.out.println("the length of longest subarray with sum "+k+" is "+ len);
	}

}
