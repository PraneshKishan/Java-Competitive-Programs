package problem_solving;

import java.util.*;

public class Modular_Exponentiation {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int x = scan.nextInt();
		int n = scan.nextInt();
		int m = scan.nextInt();
		
		int xpown = (int) Math.pow(x, n);
		int ans = xpown % m;
		
		System.out.println(ans);
		
	}

}
