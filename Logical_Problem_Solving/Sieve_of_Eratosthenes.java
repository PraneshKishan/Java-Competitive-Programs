package problem_solving;

import java.util.*;

public class Sieve_of_Eratosthenes {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		boolean[] arr = new boolean[n+1];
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
				System.out.print(i+" ");
			}
		}
		
		
				
	}

}
