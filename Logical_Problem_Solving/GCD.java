package problem_solving;

import java.util.*;

public class GCD {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int a = scan.nextInt();
		int b = scan.nextInt();
		int res = Math.min(a, b);
		
		while(res > 0) {
			if(a%res == 0 && b%res == 0) {
				break;
			}
			else {
				res--;
			}
		}
		System.out.println(res);
	}

}
