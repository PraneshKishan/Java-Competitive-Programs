package Data_Structures;

import java.util.*;

public class Small_diff_triplet_from_three_arr {
	public static void main(String[] args) {
		int[] arr1 = {5,2,8};
		int[] arr2 = {10,7,12};
		int[] arr3 = {9,14,6};
		int n = arr1.length;
		
		ArrayList<int[]> triplets = new ArrayList<>();
		ArrayList<Integer> diff_arr = new ArrayList<>();
		ArrayList<Integer> sum_arr = new ArrayList<>();
//		int[][] triplets = new int[n][9];
//		int[] diff_arr = new int[n*3*3];
//		int[] sum_arr = new int[n*3*3];
		
		int small_diff = Integer.MAX_VALUE;
		int small_sum = Integer.MAX_VALUE;
		
//		int index = 0;
		
		for(int i=0;i<n;i++) {
//			System.out.println("i: "+i);
			int[] temp_triplets = new int[n];
			temp_triplets[0] = arr1[i];
			for(int j=0;j<n;j++) {
//				System.out.println("j: "+j);
				temp_triplets[1] = arr2[j];
				for(int k=0;k<n;k++) {
//					System.out.println("k: "+k);
					temp_triplets[2] = arr3[k];
					int diff = calc_diff(temp_triplets,n);
					int sum = calc_sum(temp_triplets,n);
//					triplets[index] = temp_triplets;
					triplets.add(temp_triplets.clone());
					diff_arr.add(diff);
					sum_arr.add(sum);
					if(diff < small_diff) {
						small_diff = diff;
					}
					if(sum < small_sum) {
						small_sum = sum;
					}
//					System.out.println("index: "+index);
//					index++;
				}
			}
		}
		
		ArrayList<Integer> small_diff_ind = new ArrayList<>();
		for(int i=0;i<diff_arr.size();i++) {
			if(diff_arr.get(i) == small_diff) {
				small_diff_ind.add(i);
			}
		}
		int small_sum_ind = Integer.MAX_VALUE;
		for(int i=0;i<small_diff_ind.size();i++) {
			if(sum_arr.get(small_diff_ind.get(i)) < small_sum_ind) {
				small_sum_ind = small_diff_ind.get(i);
			}
		}
		System.out.println(small_sum_ind);
		System.out.println(Arrays.toString(triplets.get(small_sum_ind)));
//		System.out.println(triplets);
		for(int[] val:triplets){
			System.out.print(Arrays.toString(val)+" ");
		}
		
	}
	
	static int calc_diff(int[] triplets_arr,int n) {
		int max_num = Integer.MIN_VALUE;
		int min_num = Integer.MAX_VALUE;
		for(int i=0;i<n;i++) {
			if(triplets_arr[i] > max_num) {
				max_num = triplets_arr[i];
			}
			if(triplets_arr[i] < min_num) {
				min_num = triplets_arr[i];
			}
		}
		
		int diff_ans = max_num-min_num;
		return diff_ans;
	}
	
	static int calc_sum(int[] triplets_arr,int n) {
		int sum_ans = 0;
		for(int i=0;i<n;i++) {
			sum_ans += triplets_arr[i];
		}
		return sum_ans;
	}
}
