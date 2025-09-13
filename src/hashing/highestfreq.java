package hashing;

import java.util.*;

public class highestfreq {
	public static void main(String [] args) {
		Map<Integer, Integer> mp=new HashMap<>();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=sc.nextInt();
		System.out.println("Enter the elements of array");
		int a[]=new int[n];
		for (int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		System.out.println("elements of array");
		for (int i=0;i<n;i++) {
			System.out.println(a[i]);
		}
		for(int i=0;i<n;i++) {
			if(mp.containsKey(a[i])) {
				mp.put(a[i], mp.get(a[i])+1);
			}
			else {
				mp.put(a[i], 1);
			}
		}
		int maxele=0,minele=0;
		int minfreq=n,maxfreq=0;
		for(Map.Entry<Integer,Integer> e:mp.entrySet()) {
			int count=e.getValue();
			int element=e.getKey();
			if(count>maxfreq) {
				maxfreq=count;
				maxele=element;
			}
			if(count<minfreq) {
				minfreq=count;
				minele=element;
			}
			
			
		}
		System.out.println("Highest frequency pair" +maxele+":"+maxfreq);
		System.out.println("lowest frequency pair" +minele+":"+minfreq);
	}
	

}
