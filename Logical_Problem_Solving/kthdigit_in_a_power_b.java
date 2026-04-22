package problem_solving;

import java.util.*;

public class kthdigit_in_a_power_b {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int a = scan.nextInt();
		int b = scan.nextInt();
		int k = scan.nextInt();
		int val = 1;
		for(int i=0;i<b;i++) {
			val *= a;
		}
		int count = 0;
		int tempval = val;
		while(tempval > 0) {
			int rem = tempval % 10;
			count++;
			tempval /= 10;
			if(count == k) {
				System.out.println(rem);
				break;
			}
		}
	}

}
