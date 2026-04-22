package problem_solving;

import java.util.*;

public class Calc_angle_in_clock {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String s = scan.nextLine();
		
		int h = Integer.parseInt(s.substring(0,2));
		int m = Integer.parseInt(s.substring(3,5));
		
		h = h % 12;
		
		double hrangle = 30*h+0.5*m;
		double minangle = 6*m;
		
		double angle = Math.abs(hrangle-minangle);
		
		double min_res = getmin(360-angle,angle);
		
		System.out.println(min_res);
	}
	
	public static double getmin(double x,double y)
	{
		if(x < y) {
			return x;
		}
		return y;
	}
}
