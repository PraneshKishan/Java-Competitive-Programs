package Data_Structures;

import java.util.*;

public class Pair_sum_in_a_sorted_and_rotated_arr {
	public static void main(String[] args) {
		int[] arr = {11, 11, 15, 26, 38, 9, 10};
		int n = arr.length;
		int target = 35;
		ArrayList<Integer> pair = new ArrayList<>();
		int i=0;
		int j = n-1;
		
		while(i < j) {
			int sum = arr[i] + arr[j];
			System.out.println("sum: "+sum);
			if(sum == target) {
				System.out.println("yes");
				pair.add(arr[i]);
				pair.add(arr[j]);
				break;
			}
			else if(sum < target) {
				j--;
			}
			else if(sum > target) {
				i++;
			}
		}
		
		System.out.println(pair);
	}
}
