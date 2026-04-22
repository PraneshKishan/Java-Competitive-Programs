package problem_solving;

import java.util.*;

public class GCD_of_two_numbers_by_me {
	public static void main(String[] args) {
		int a = 270;
		int b = 192;
		
		while(a !=0 && b != 0) {
			
			int rem = a % b;
			a = b;
			b = rem;
		}
		
		if(a == 0) {
			System.out.println("GCD: "+b);
		}
		else if(b == 0){
			System.out.println("GCD: "+a);
		}
	}
}
