package Data_Structures;

import java.util.*;

public class Zoho_q2 {
	public static void main(String[] args) {
//		int[] arr = {-6,-7,10,-1,8,-8,13};//Ans: -6,-7,10,13
		//int[] arr = {8,-8};
		int[] arr = {10,2,-5};
		//10,-5 = 10 stays in ans
		//5,-10 = -10 goes to ans
		//8,-8 = nothing is added
		//-8,8 = -8,8 both stays and adds in answer
		int n = arr.length;
		ArrayList<Integer> ans = new ArrayList<>();
		ans.add(arr[0]);
		for(int i=1;i<n;i++) {
			System.out.println("i: "+i);
			System.out.println("arr[i]: "+arr[i]);
			if(arr[i] < 0) {
				
				findPrevs(ans,i,arr[i]);
			}
			else if(arr[i] > 0){
				ans.add(arr[i]);
			}
			
		}
		System.out.println(ans);
	}
	
	
	static void findPrevs(ArrayList<Integer> ans,int ind,int cur_ele) {
		for(int i=ans.size()-1;i>=0;i--) {
			System.out.println("Inside findPrevs function...");
			System.out.println("ans_ind: "+i);
			int prev_ele = ans.get(i);
			
			System.out.println("prev_ele: "+prev_ele);
			
			if(prev_ele > 0) {
				if(prev_ele < Math.abs(cur_ele)) {
					System.out.println("if running...");
					System.out.println("cur_ele: "+cur_ele);
					ans.remove(i);
					ans.add(cur_ele);
				}
				else if(prev_ele > Math.abs(cur_ele)) {
					System.out.println("else if 1 running....");
					break;
				}
				else if(prev_ele == Math.abs(cur_ele)) {
					System.out.println("else if 2 running...");
//					ans.add(cur_ele);
					ans.remove(i);
				}
			}
			else if(prev_ele < 0) {
				ans.add(cur_ele);
			}
			System.out.println("ans: "+ans);
			
		}
	}
}
