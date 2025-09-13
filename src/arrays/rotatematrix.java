package arrays;

import java.util.*;

public class rotatematrix {
	public static void main(String []args) {
		ArrayList<ArrayList<Integer>> matrix=new ArrayList<>();
		matrix.add(new ArrayList<>(Arrays.asList(1,2,3)));
		matrix.add(new ArrayList<>(Arrays.asList(4,5,6)));
		matrix.add(new ArrayList<>(Arrays.asList(7,8,9)));
		int n=matrix.size();
		int m=matrix.get(0).size();
		for(int i=0;i<n;i++) {
			for(int j=i+1;j<m;j++) {
				int temp=matrix.get(i).get(j);
				matrix.get(i).set(j,matrix.get(j).get(i));
				matrix.get(j).set(i, temp);
				
			}
		}
		for(int i=0;i<n;i++) {
			int low=0;
			int high=n-1;
			while(low<high) {
				int temp=matrix.get(i).get(low);
				matrix.get(i).set(low, matrix.get(i).get(high));
				matrix.get(i).set(high, temp);
				low++;
				high--;			}
		}
		System.out.print(matrix);
	}

}
