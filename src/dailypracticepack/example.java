package dailypracticepack;

public class example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Nandini";
		StringBuffer sb=new StringBuffer(2*s.length());
		for (int i=0;i<s.length();i++){
				sb.append(s.charAt(i));
				sb.append(i+1);
			}
		System.out.println(sb);
			
			

	}

}
