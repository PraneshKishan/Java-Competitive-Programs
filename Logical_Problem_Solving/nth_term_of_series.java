package problem_solving;

import java.util.*;

public class nth_term_of_series {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		ArrayList<Integer> nums = new ArrayList<>();
		nums.add(1);
		nums.add(3);
		nums.add(6);
		nums.add(10);
		nums.add(15);
		nums.add(21);
		
		if(n <= 6) {
			System.out.println(nums.get(n-1));
		}
		else {
			for(int i=8;i<=n;i++) {
				int val = nums.get(n-2)+(n+1);
				nums.add(val);
			}
			System.out.println(nums.get(n-1));
		}
	}
}
