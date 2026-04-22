package problem_solving;

import java.util.*;

public class armstrong_number {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		
		int dig_count = 0;
		
		int tempval = n;
		while(tempval > 0) {
			dig_count += 1;
			tempval /= 10;
		}
		
		int res = 0;
		int tempnum = n;
		while(tempnum > 0) {
			int rem = tempnum % 10;
			int val = (int) Math.pow(rem, dig_count);
			res += val;
			tempnum /= 10;
			
		}
		
		if(res == n) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
		

	}
}
