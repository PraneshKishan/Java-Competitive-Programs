package DS_Algorithms;

import java.util.*;

public class Minimum_distance_between_two_points {
	public static void main(String[] args) {
		int[][] arr = {{-1,-2},{0,0},{1,2},{2,3}};
		int n = arr.length;
		
		double min_d = Double.MAX_VALUE;
		
		for(int i=0;i<n;i++) {
			int x1 = arr[i][0];
			
			int y1 = arr[i][1];
			for(int j=i+1;j<n;j++) {
//				System.out.println("i: "+i+"  j: "+j);
				int x2 = arr[j][0];
				int y2 = arr[j][1];
				
				double d = find_dist(x1,x2,y1,y2);
				if(d < min_d) {
					min_d = d;
				}
			}
		}
		
		System.out.println(min_d);
	}
	
	public static double find_dist(int x1,int x2,int y1,int y2) {
		int x_sqr = (x2 - x1)*(x2 - x1);
		int y_sqr = (y2 - y1)*(y2 - y1);
		double res = Math.sqrt(x_sqr + y_sqr);
		return res;
	}
}
