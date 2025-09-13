package arrays;

import java.util.*;

public class unionofsortedarrays {
	public static void main(String[] args) {
	int[] a1= {1,1,2,3,4,4,5,6};
	int n1=a1.length;
	int[] a2= {1,2,3,3,4,5,6,7,8};
	int n2=a2.length;
    ArrayList<Integer> al=new ArrayList<>();
    /*this is brute force using set
	HashSet<Integer> s=new HashSet<>();
	for(int i=0;i<n1;i++) {
		s.add(a1[i]);
	}
	for(int j=0;j<n2;j++) {
		s.add(a2[j]);
	}
	for(int it:s) {
		al.add(it);
	}
	for(int it:al) {
		System.out.print(it+" ");
	}*/
    int i=0,j=0;
    while(i<n1 && j<n2) {
    	if(a1[i]<=a2[j] ) {
    		if(al.size()==0 || al.get(al.size()-1)!= a1[i]) {
    			al.add(a1[i]);
    		}
    		i++;
    	}
    		else {
    			if(al.size()==0 || al.get(al.size()-1)!= a2[j]) {
        			al.add(a2[j]);
        		}
    			j++;
    			
    		}
    }
    	while(i<n1) {
    		    if (al.get(al.size()-1) != a1[i])
    		      al.add(a1[i]);
    		    i++;
    	}
    		  while (j < n2) // If any elements left in arr2
    		  {
    		    if (al.get(al.size()-1) != a2[j])
    		      al.add(a2[j]);
    		    j++;
    		  }
    	
    	for(int it:al) {
    		System.out.print(it+" ");
    	}
		
	}
}


