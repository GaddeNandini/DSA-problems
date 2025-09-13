package arrays;

public class pascalstriangle {
	/*Variation 1: Given row number r and column number c. Print the element at position (r, c) in Pascal’s triangle.
        if row and column is given then then the number at that position is row-1 combination of 
        col-1 ncr
	static int ncr(int r,int c) {
		r=r-1;c=c-1;
		int res=1;
		for(int i=0;i<c;i++) {
			res=res*(r-i);
			res=res/(i+1);
		}
		return res;
	}*/
	/*Variation 2: Given the row number n. Print the n-th row of Pascal’s triangle.*/
	public static void main(String[] args) {
		//System.out.println(ncr(4,3));
		int n=6;
		for(int j=1;j<=n;j++) {
		int ans=1;
		System.out.print(ans+" ");
		for(int i=1;i<j;i++) {
			ans=ans*(j-i);
			ans=ans/i;
			System.out.print(ans+" ");
		}
		System.out.println();
		}
	}


}
