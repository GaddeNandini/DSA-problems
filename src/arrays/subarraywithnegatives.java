package arrays;
import java.util.*;
public class subarraywithnegatives {
	public static void main(String[]args) {
		int[] a= {1,2,-1,4,1,-1,1,3,-2,5,2};
	    int n=a.length;
	    int k=5;
	    Map<Long,Integer> mp=new HashMap<>();
	    int maxlen=0;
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
	    		mp.put(sum,i);
	    	}
	    	
	    	
	    }
	   System.out.println(maxlen); 
	}

}
