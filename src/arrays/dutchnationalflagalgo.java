package arrays;


public class dutchnationalflagalgo {
	public static void main(String[]args) {
		int[] a= {1,0,1,0,1,2,1,0,2,1,2};
	    int n=a.length;
	    int low=0,mid=0,high=n-1;
	    int temp;
	    while(mid<=high) {
	    	if(a[mid]==0) {
	    		temp=a[low];
	    		a[low]=a[mid];
	    		a[mid]=temp;
	    		low++;
	    		mid++;
	    	}
	    	else if(a[mid]==1) {
	    		mid++;
	    	}
	    	else {
	    		temp=a[mid];
	    		a[mid]=a[high];
	    		a[high]=temp;
	    		high--;
	    	}
	    }
	    for(int i=0;i<n;i++) {
	    	System.out.print(a[i]+" ");
	    }
	}

}
