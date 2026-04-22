package problem_solving;

import java.util.*;

public class power_of_another {
	public static void main(String[] args) {
		int x = 10;
		int y = 1000;
		boolean isPower = false;
		int n = 0;
		int power = (int) Math.pow(x, n);
		while(power <= y) {
			if(power == y) {
				isPower = true;
				break;
			}
			else {
				n++;
				power = (int) Math.pow(x, n);
			}
		}
		System.out.println(isPower);
	}

}
