package DS_Algorithms;

import java.util.*;

public class Linear_search_in_recursion {
	public static void main(String[] args) {
		int[] arr = {3,2,1,18,18};
		
		ArrayList<Integer> ans = new ArrayList<>();
		ls(arr,0,18,ans);
		System.out.println(ans);
		
	}
	
	static ArrayList<Integer> ls(int[] arr,int i,int target,ArrayList<Integer> ans) {
		if(arr[i] == target) {
			ans.add(i);
			
		}
		if(i == arr.length-1) {
			return ans;
		}
		
		return ls(arr,i+1,target,ans);
	}
}
