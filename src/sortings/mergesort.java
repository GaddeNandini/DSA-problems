package sortings;
import java.util.*;
public class mergesort {
	static void merge(int[] arr, int low, int high, int mid) {
		ArrayList<Integer> temp=new ArrayList<>();
		int right=low;
		int left=mid+1;
		while(right<=mid && left<=high) {
			if(arr[right]<=arr[left]) {
				temp.add(arr[right]);
				right++;
			}
			else {
				temp.add(arr[left]);
				left++;
			}
		}
		while(right<=mid) {
			temp.add(arr[right]);
			right++;
		}
		while(left<=high) {
			temp.add(arr[left]);
			left++;
		}
		for(int i=low;i<=high;i++) {
			arr[i]=temp.get(i-low);
		}
	}
	static void mergesrt(int[] arr,int low,int high) {
		if(low>=high) return;
		int mid=(low+high)/2;
		mergesrt(arr,low,mid);
		mergesrt(arr,mid+1,high);
		merge(arr,low,high,mid);
	}
	public static void main(String []args) {
		int[] a= {24,35,45,32,1,6,3};
		int n=a.length;
		mergesrt(a,0,n-1);
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
	}

}
