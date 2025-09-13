package arrays;

public class majorityelementnby3 {
	public static void main(String[] args) {
		int[] a= {1,1,2,3,1,1,3,3};
		int n=a.length;
		int cnt1=0,cnt2=0;
		int el1=Integer.MIN_VALUE;
		int el2=Integer.MIN_VALUE;
		for(int i=0;i<n;i++) {
			if(cnt1==0 && el2!=a[i]) {
				cnt1=1;
				el1=a[i];
			}
			else if(cnt2==0 && el1!=a[i]) {
				cnt2=1;
				el2=a[i];
			}
			else if(el1==a[i]) {
				cnt1++;
			}
			else if(el2==a[i]) {
				cnt2++;
			}
			else {
				cnt1--;
				cnt2--;
			}
		}
		System.out.print(el1+","+el2);
	}

}
