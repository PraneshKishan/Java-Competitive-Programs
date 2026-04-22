package problem_solving;

import java.util.*;

public class perfect_number {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int val = 0;
		
		for(int i=1;i<n;i++) {
			if(n % i == 0) {
				val += i;
			}

		}
		
		if(val == n) {
			System.out.println("true");
			
		}
		else {
			System.out.println("false");
		}
		
	}

}
