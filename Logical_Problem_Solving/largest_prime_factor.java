package problem_solving;

import java.util.*;

public class largest_prime_factor {
	public static void main(String[] argsa) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		ArrayList<Integer> arr = new ArrayList<>();
		for(int i=2;i<=n;i++) {
			while(n%i == 0) {
				if(isPresentarr(i,arr) == false) {
					arr.add(i);
				}
				n /= i;
			}
		}
		int largest = 0;
		for(int val:arr) {
			if(val>largest) {
				largest = val;
			}
		}
		System.out.println(largest);
	}
	
	public static boolean isPresentarr(int n, ArrayList<Integer> arr) {
		boolean isPresent = false;
		for(int val:arr) {
			if(val == n) {
				isPresent = true;
				break;
			}
		}
		return isPresent;
	}
}
