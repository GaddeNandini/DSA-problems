package hashing;

import java.util.*;

public class frequency {
	public static void main(String [] args) {
		Map<Integer,Integer> mp=new HashMap<>();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter the elements of array");
		for (int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("elements of array");
		for (int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
		for(int i=0;i<n;i++) {
			if(mp.containsKey(arr[i])) {
				mp.put(arr[i], mp.get(arr[i])+1);
			}
			else {
				mp.put(arr[i], 1);
			}
		}
		System.out.println("frequencies of elements");
		int maxfeq=0,minfeq=n;
		int maxele=0,minele=0;
		for(Map.Entry<Integer,Integer> e:mp.entrySet()) {
			System.out.println(e.getKey()+" " + e.getValue());
			}
	}
}
