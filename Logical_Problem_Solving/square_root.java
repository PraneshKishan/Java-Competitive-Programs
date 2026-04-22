package problem_solving;

import java.util.*;

public class square_root {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int low = 1;
		int high = n;
		int res = 0;
		boolean ansfound = false;
		
		while(ansfound == false) {
			int mid = (low + high / 2);
			
			if(mid * mid > n) {
				high = mid - 1;
			}
			else if(mid * mid <= n) {
				res = mid;
				low = mid + 1;
			}
			if(mid == res) {
				ansfound = true;
			}
		}
		
		System.out.println(res);
		
	}

}
