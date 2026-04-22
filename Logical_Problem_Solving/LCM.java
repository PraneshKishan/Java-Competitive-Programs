package problem_solving;

import java.util.*;

public class LCM {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int a = scan.nextInt();
		int b = scan.nextInt();
		
		int max = Math.max(a, b);
		int min = Math.min(a, b);
		
		for(int i=max;i<=a*b;i+=max) {
			if(i % min == 0) {
				System.out.println(i);
				break;
			}
			else {
				System.out.println(a*b);
				break;
			}
		}
	}

}
