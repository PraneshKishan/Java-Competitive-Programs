package Data_Structures;

import java.util.*;

public class Trapping_rainwater {
	public static void main(String[] args) {
//		int[] arr = {3, 0, 1, 0, 4, 0, 2};
//		int[] arr = {3, 0, 2, 0, 4};
		int[] arr = {1, 2, 3, 4};
		
		int n = arr.length;
		int ind = 1;
		int i = 0;
		int water = 0;
		int bricks = 0;
		
		while(ind < n) {
			int limit = 0;
			int space = 0;
			
			if((arr[ind] >= arr[i]) || (ind == n-1)) {
				space = (ind - (i+1));
				limit = Math.min(arr[i], arr[ind]);
				int calc = ((space * limit) - bricks);
				water += calc;
				i = ind;
				bricks = 0;
			}
			else if(arr[ind] < arr[i]) {
				bricks += arr[ind];
			}
			ind++;
		}
		System.out.println(water);
	}
}
