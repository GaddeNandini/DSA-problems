package arrays;

public class scndlargest {
	public static void main(String []args) {
		int[] arr= {23,45,67,32,1,56,78};
		int n=arr.length;
		int largest=arr[0];
		int scndlargest=0;
		for(int i=0;i<n;i++) {
			if(arr[i]>largest) {
				int temp=largest;
				largest=arr[i];
				scndlargest=temp;
			}
			else if(arr[i]>scndlargest && arr[i]!=largest) {
				scndlargest=arr[i];
			}
		}
		System.out.println("second largest: "+scndlargest);
	}
}
