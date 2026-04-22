package Data_Structures;

import java.util.*;

public class Stock_buy_sell_atmost_k_times {
	public static void main(String[] args) {
		int[] arr = {1,10,90,1,7,70};
//		int[] arr = {10,22,5,80};
//		int[] arr = {90, 80, 70, 60, 50};
		int n = arr.length;
		int k = 2;
		int k_dup = k-1;
		
		
		
		ArrayList<ArrayList<Integer>> indices = new ArrayList<>();
		ArrayList<Integer> all_prof = new ArrayList<>();
		
		ArrayList<Stock_buy_sell_data> obj = new ArrayList<>();
		while(n>0) {
			for(int i=0;i<n;i++) {
				//Object
				Stock_buy_sell_data profit_calc = new Stock_buy_sell_data();
				
				ArrayList<Integer> prof_arr = new ArrayList<>();
				ArrayList<Integer> ind_arr = new ArrayList<>();
				for(int j=i;j<n;j++) {
//					System.out.print(j+" ");
					prof_arr.add(arr[j]);
					ind_arr.add(j);
				}
				int prof_arr_len = prof_arr.size();
				indices.add(ind_arr);
				int profit = prof_arr.get(prof_arr_len-1) - prof_arr.get(0);
				all_prof.add(profit);
				
				profit_calc.startidx = ind_arr.get(0);
				profit_calc.endidx = ind_arr.get(prof_arr_len-1);
				profit_calc.profit_val = profit;
				
				obj.add(profit_calc);
				
			}
			n--;
		}
		System.out.println(indices);
		System.out.println(all_prof);
//		System.out.println(all_prof);
		Collections.sort(all_prof,Collections.reverseOrder());
		System.out.println(all_prof);
//		for(int ind=0;ind<k;ind++) {
//			System.out.println(all_prof.get(ind));
//		}
		
		int obj_n = obj.size();
//		for(int i=0;i<obj_n;i++) {
//			System.out.println("Profit: "+obj.get(i).profit_val+" Start_index: "+obj.get(i).startidx+" End_index: "+obj.get(i).endidx);
//		}
//		int res = all_prof.get(0);
//		int res_dup = all_prof.get(0);
//		for(int i=0;i<obj_n;i++) {
//			if(res_dup == obj.get(i).profit_val) {
//				if(obj.get(i).startidx == 0) {
//					res = obj.get(i).profit_val;
//				}
//			}
//		}
//		k_dup++;
		int res = all_prof.get(0);
		int curr_start = 0;
		int curr_end = 0;
		int curr_start_profit_val = all_prof.get(0);
		System.out.println("res efore start:"+res);
		for(int i=0;i<obj_n;i++) {
			if(obj.get(i).profit_val == curr_start_profit_val) {
				curr_start = obj.get(i).startidx;
				curr_end = obj.get(i).endidx;
			}
		}
		ArrayList<Integer> start_idx_arr = new ArrayList<>();
		ArrayList<Integer> end_idx_arr = new ArrayList<>();
		
		start_idx_arr.add(curr_start);
		end_idx_arr.add(curr_end);
		
		System.out.println("start_idx_arr: "+start_idx_arr);
		System.out.println("end_idx_arr: "+end_idx_arr);
		if(k_dup>0) {
			for(int i=1;i<all_prof.size();i++) {
				System.out.println("i: "+i);
				int next_profit = all_prof.get(i);
				System.out.println("All_profit[i]: "+next_profit);
				int next_startidx = 0;
				int next_endidx = 0;
				for(int obj_ind=0;obj_ind<obj_n;obj_ind++) {
					if(obj.get(obj_ind).profit_val == next_profit) {
						next_startidx = obj.get(obj_ind).startidx;
						next_endidx = obj.get(obj_ind).endidx;
					}
				}
//				int profit_idx_obj = obj.indexOf(ele);
//				System.out.println(" profit_idx_obj: "+profit_idx_obj );
//				int next_profit = obj.get(profit_idx_obj).profit_val ;
				
				System.out.println("next_startidx: "+ next_startidx);
				System.out.println(" next_endidx: "+ next_endidx);
				System.out.println("next_profit: "+next_profit);
				boolean hasStartidx = false;
				boolean hasEndidx = false;
				
				if(start_idx_arr.contains(next_startidx) || end_idx_arr.contains(next_startidx)) {
					hasStartidx = true;
				}
				if(end_idx_arr.contains(next_endidx) || start_idx_arr.contains(next_endidx)) {
					hasEndidx = true;
					
				}
				if(!hasStartidx && !hasEndidx) {
					System.out.println("hasStrtidx in if: "+hasStartidx);
					System.out.println("hasendidx in if: "+hasEndidx);
					System.out.println("New adding pofit: "+next_profit);
					res += next_profit;
					k_dup--;
					
				}
				if(k_dup == 0) {
					break;
				}
				
			}
		}
		
		System.out.println("Result: "+res);
		

//		System.out.println("curr start: "+curr_start);
//		for(int i=0;i<obj_n;i++) {
////			 int curr_end = obj.get(i).endidx;
//			if(curr_end < curr_start){
////				System.out.println("curr_end"+curr_end);
////				System.out.println("curr start: "+curr_start);
//				int curr_nxt_prof = obj.get(i).profit_val;
//				System.out.println("curr_nxt_prof "+curr_nxt_prof);
//				res+=curr_nxt_prof;
//				k_dup++;
//			}
//			if(k_dup == k) {
//				break;
//			}
//		}
//		System.out.println("Result: "+res);
		
		
		
		
		
//		while(n>0) {
//			for(int i=0;i<n;i++) {
//				
//				for(int j=i;j<n;j++) {
//					System.out.print(j+" ");
//					
//				}
//				System.out.println();
//			}
//			n--;
//		}
		
		
//		int k=1;
//		int k_dup = k;
//		int i=0;
//		int j=1;
//		int profit = 0;
//		
//		ArrayList<Integer> profit_arr = new ArrayList<>();
//		int buy = -1;
//		while(j<=n-1) {
//			if(arr[j] > arr[i]) {
//				if(buy == -1) {
//					buy = i;
//				}
//				
//				if(j == n-1) {
//					profit = arr[j] - arr[buy];
//					profit_arr.add(profit);
//				}
//				
//			}
//			else if(arr[j] < arr[i]) {
//				if(buy != -1) {
//					profit = arr[i] - arr[buy];
//					profit_arr.add(profit);
//					buy = -1;
//					k--;
//				}
//				
//			}
//			
//			i++;
//			j++;
//			
//		}
//		
//		Collections.sort(profit_arr,Collections.reverseOrder());
//		System.out.println(profit_arr);
//		int res = 0;
//		int val = 0;
//		int profit_arr_len = profit_arr.size();
////		for(int val=0;val<k_dup;val++) {
////			res += profit_arr.get(val);
////		}
////		System.out.println(res);
//		
//		if(profit_arr_len <= k_dup) {
//			while(val < profit_arr_len){
//				res += profit_arr.get(val);
//				val++;
//			}
//		}
//		System.out.println(res);
//		
		
//		int profit = 0;
//		
//		int k = 2;
////		int i=1;
////		while(k>0) {
////
////			if(arr[i] > arr[i-1]) {
////				profit += arr[i] - arr[i-1];
////				i++;
////			}
////			else if(arr[i] < arr[i-1]) {
////				k--;
////				i++;
////			}
////				
////			if(i == n-1) {
////				k--;
////			}
////		}
//		ArrayList<Integer> profit_arr = new ArrayList<>();
//		int buy = 0;
//		for(int i=1;i<n;i++) {
//			if(arr[i] > arr[i-1]) {
////				profit += arr[i] - arr[i-1];
//				if(buy == 0) {
//					buy = arr[i-1];
//				}
//				if(i == n-1) {
//					profit += arr[i] - buy;
//					profit_arr.add(profit);
//				}
//			}
//			else if(arr[i] < arr[i-1]) {
//				profit = arr[i-1] - buy;
//				profit_arr.add(profit);
//				buy = 0;
//				profit = 0;
//			}
//		}
//		
//		Collections.sort(profit_arr,Collections.reverseOrder());
//		System.out.println(profit_arr);
//		int res = 0;
//		for(int i=0;i<k;i++) {
//			res += profit_arr.get(i);
//		}
//		System.out.println(res);

	}
}
