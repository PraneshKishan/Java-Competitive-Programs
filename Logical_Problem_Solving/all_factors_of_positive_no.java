package problem_solving;

import java.util.*;

public class all_factors_of_positive_no {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		ArrayList<Integer> arr = new ArrayList<>();
		int n = scan.nextInt();
		
		for(int i=1;i<=n;i++) {
			if(n % i == 0) {
				arr.add(i);
			}
		}
		System.out.println(arr);
	}
}
