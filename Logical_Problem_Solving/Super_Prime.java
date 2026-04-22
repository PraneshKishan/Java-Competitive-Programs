package problem_solving;

import java.util.*;

public class Super_Prime {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		boolean[] arr = new boolean[n+1];
		ArrayList<Integer> primes = new ArrayList<>();
		
		for(int i=0;i<=n;i++) {
			arr[i] = true;
		}
		arr[0] = false;
		arr[1] = false;
		
		for(int i=2;i*i <= n;i++) {
			if(arr[i]) {
				for(int j=i*i;j<=n;j+=i) {
					arr[j] = false;
				}
			}
		}
		
		for(int i=2;i<=n;i++) {
			if(arr[i]) {
				primes.add(i);
			}
		}
		
		for(int i=0;i<primes.size();i++) {
			boolean is_i_prime = isPrime(i+1);
			if(is_i_prime) {
				System.out.println(primes.get(i)+" ");
			}
		}
		
		
				
	}
	
	public static boolean isPrime(int num) {
		if(num < 2) {
			return false;
		}
		for(int i=2;i*i<=num;i++) {
			if(num % i == 0) {
				return false;
			}
		}
		return true;
	}

}
