package problem_solving;

import java.util.*;

public class pair_cube_count {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int count = 0;
		
		for(int i=1;i<n;i++) {
			for(int j=1;j<n;j++) {
				if((i * i * i) + (j * j * j) == n) {
					count++;
				}
			}
		}
		System.out.println(count);
		
	}
}
