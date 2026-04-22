package DS_Algorithms;

import java.util.*;

public class Partition_into_minimum_subsets {
	public static void main(String[] args) {
		int[] arr = {100, 56, 5, 6, 102, 58, 101, 57, 7, 103, 59};
		int n = arr.length;
		bubble_sort(arr,n);
		int count = 1;
		for(int i=0;i<n-1;i++) {
			if((arr[i+1] - arr[i]) > 1) {
				count++;
			}
		}
		
//		int[][] all_subs = new int[count][];
		ArrayList<ArrayList<Integer>> all_sub = new ArrayList<>();
		int start = 0;
		
		for(int i=0;i<count;i++) {
//			System.out.println("i: "+i);
			ArrayList<Integer> sub = new ArrayList<>();
			System.out.println("start: "+start);
			for(int j=start;j<n-1;j++) {
				
				System.out.println("i: "+i+"  j: "+j);
				if(arr[j+1] - arr[j] == 1) {
					sub.add(arr[j]);
				}
				else if(arr[j+1] - arr[j] > 1) {
					sub.add(arr[j]);
					start = j+1;
					break;
				}
			}
			all_sub.add(sub);
		}
		System.out.println(all_sub);
		System.out.println("Answer: "+count);
		
	}

	
	public static void bubble_sort(int[] arr,int n) {
		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i-1;j++) {
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
	}

}
