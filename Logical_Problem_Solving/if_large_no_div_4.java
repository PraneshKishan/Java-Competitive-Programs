package problem_solving;

public class if_large_no_div_4 {
	public static void main(String[] args) {
		String s = "1124";
		String StoInt = "";
		for(int i=s.length()-2;i<=s.length()-1;i++) {
			StoInt += s.charAt(i);
		}
		
		int n = Integer.parseInt(StoInt);
//		System.out.println(n);
		if(n % 4 == 0) {
			System.out.println("Yes");
		}
		else {
			System.out.println("no");
		}
		
	}
}
