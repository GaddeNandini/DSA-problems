package arrays;
import java.util.*;

public class alternatingnegpos {
	public static void main(String[] args) {
		int a[]= {7,1,-5,-4,3,-6,2};
		int n=a.length;
		ArrayList<Integer> pos= new ArrayList<>();
		ArrayList<Integer> neg= new ArrayList<>();
		ArrayList<Integer> ans= new ArrayList<>();
		for(int i=0;i<n;i++) {
			if(a[i]>0) {
				pos.add(a[i]);
			}
			else {
				neg.add(a[i]);
			}
		}
		int poslen=pos.size();
		int neglen=neg.size();
		int j=0;
		if(poslen<neglen) {
			for(int i=0;i<poslen;i++) {
				if(i%2==0) {
				    ans.add(pos.get(i));
			}
				else {
					ans.add(neg.get(j++));
				}
				
		}
			for(int i=poslen;i<neglen;i++) {
				ans.add(neg.get(i));
			}
		}
			else {
				for(int i=0;i<neglen;i++) {
					if(i%2==0) {
					    ans.add(pos.get(i));
					}	
					else {
						ans.add(neg.get(j++));
					}
					
				}
				for(int i=neglen;i<poslen;i++) {
					ans.add(pos.get(i));
				}
			}
		System.out.println(ans);
		
	}
	}

