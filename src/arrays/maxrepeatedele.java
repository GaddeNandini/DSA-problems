package arrays;

public class maxrepeatedele {
	public static void main(String[] args) {
		int[] a= {1,3,5,5,2,5,5,5,5};
		int n=a.length;
		int cnt=0;
		int ele=0;
		for(int i=0;i<n;i++) {
			if(cnt==0) {
				cnt=cnt+1;
				ele=a[i];
			}else if(ele==a[i]) cnt++;
			else {
				cnt--;
			}
		}
		System.out.println("the element that repeated "+n/2+" times is "+ele);
	}

}
