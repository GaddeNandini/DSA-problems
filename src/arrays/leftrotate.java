package arrays;

public class leftrotate {
	public static void main(String[] args) {
		//the brute force approach is storing in temporary array and copying it 
		//the optimal approach
		int[] arr= {12,45,67,34,56,22};
		int n=arr.length;
		int temp=arr[0];
		for(int i=0;i<n-1;i++) {
			arr[i]=arr[i+1];
		}
		arr[n-1]=temp;
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
	}

}
