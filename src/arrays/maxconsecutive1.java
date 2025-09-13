package arrays;

public class maxconsecutive1 {
	public static void main(String[] args) {
		int[] a= {1,1,0,1,1,1,0,1};
		int n=a.length;
		int maxi=0;
		int cnt=0;
		for(int i=0;i<n;i++) {
			if(a[i]==1) {
				cnt+=1;
				if(maxi<cnt) {
					maxi=cnt;
				}
			}
			else {
				cnt=0;
			}
		}
		System.out.println("the max consecutive ones are :"+maxi);
	}

}
