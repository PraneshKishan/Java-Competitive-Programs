package Data_Structures;

import java.util.*;

public class Zoho_q2_recursion {
	static void findAsteroid(int[]arr,int n,int i, ArrayList<Integer> ans) {
		System.out.println("i: "+i);
		if(i == n) {
			return;
		}
		int curr_ele = arr[i];
		System.out.println("curr_ele: "+curr_ele);
		if(curr_ele < 0) {
			
			findPrevs(ans,arr[i],ans.size()-1);
		}
		else if(curr_ele > 0) {
			ans.add(arr[i]);
		}
		System.out.println("ans while runnning....: "+ans);
		findAsteroid(arr,n,i+1,ans);
	}
	
	static void findPrevs(ArrayList<Integer> ans,int curr_ele,int ans_ind) {
		if(ans_ind < 0) {
			return;
		}
		int prev_ele = ans.get(ans_ind);
		
		if(prev_ele > 0) {
			if(prev_ele < Math.abs(curr_ele)) {
				ans.remove(ans_ind);
				ans.add(curr_ele);
			}
			else if(prev_ele > Math.abs(curr_ele)) {
				return;
			}
			else if(prev_ele == Math.abs(curr_ele)) {
				ans.remove(ans_ind);
			}
		}
		else if(prev_ele < 0) {
			ans.add(curr_ele);
		}
		findPrevs(ans,curr_ele,ans_ind-1);
		
	}
	
	public static void main(String[] args) {
		int[] arr = {-6,-7,10,-1,8,-8,13};
		int n = arr.length;
		ArrayList<Integer> ans = new ArrayList<>();
		ans.add(arr[0]);
		findAsteroid(arr,n,1,ans);
		System.out.println(ans);
		
	}
}
