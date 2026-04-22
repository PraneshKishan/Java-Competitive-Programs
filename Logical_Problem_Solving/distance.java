package problem_solving;

import java.util.*;

public class distance {
	public static void main(String[] args) {
		int x1 = 3;
		int y1 = 4;
		int x2 = 4;
		int y2 = 3;
		
		double distance = Math.sqrt(Math.pow(x2-x1, 2) + Math.pow(y2 - y1, 2));
		
		System.out.println(distance);
	}

}
