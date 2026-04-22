package problem_solving;

import java.util.*;

public class digital_root {
	
	
	public static int digsum(int n) {
		int tempval = n;
		int result = 0;
		while(tempval > 0) {
			int rem = tempval % 10;
			result += rem;
			tempval /= 10;
		}
		return result;
	}
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int num = scan.nextInt();
		int sum_n = num;
		while(true) {
			if(num <= 9) {
				System.out.println(num);
				break;
			}
			else {
				num = digsum(num);
			}
		}
	}

}
