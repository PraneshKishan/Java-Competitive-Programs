package Data_Structures;

import java.util.*;

public class Calc_threshold {
	public static void main(String[] args) {
		int[] arr = {5,8,10,13,6,2};
		int n = arr.length;
		int thrs = 3;
		
		int count = 0;
		
		for(int i=0;i<n;i++) {
			int num = arr[i];
			int quo = num / thrs;
			System.out.println("i: "+i);
			System.out.println("quo: "+quo);
			int rem = num % thrs;
			System.out.println("rem: "+rem);
			int incr = quo + rem;
			count += incr;
		}
		
		System.out.println(count);
	}
}
