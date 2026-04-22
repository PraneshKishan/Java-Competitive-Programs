package problem_solving;

import java.util.*;

public class PrimeFactor {
	public static void main(String[] args) {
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
		System.out.println(arr);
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
