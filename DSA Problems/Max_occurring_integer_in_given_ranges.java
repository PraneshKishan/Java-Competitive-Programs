package Data_Structures;

import java.util.*;

public class Max_occurring_integer_in_given_ranges {
	public static void main(String[] args) {
//		int[] l = {1, 4, 3, 1};
//		int[] r = {15, 8, 5, 4};
		
		int[] l = {1, 5, 9, 13, 21};
		int[] r = {15, 8, 12, 20, 30};
		int n = l.length;
		
		int start = Integer.MAX_VALUE;
		int end = Integer.MIN_VALUE;
		for(int i=0;i<n;i++) {
			if(l[i] < start) {
				start = l[i];
			}
			if(r[i] > end) {
				end = r[i];
			}
		}
		
		ArrayList<Integer> ele = new ArrayList<>();
		ArrayList<Integer> freq = new ArrayList<>();
		int high_freq = Integer.MIN_VALUE;
		
		for(int i=start;i<end;i++) {
			int num = i;
			int count = 0;
			if(!ele.contains(i)) {
				for(int j=0;j<n;j++) {
					if(num >= l[j] && num <= r[j]) {
						count++;
					}
				}
				ele.add(num);
				freq.add(count);
				if(count > high_freq) {
					high_freq = count;
				}
			}
		}
		
		int res = Integer.MAX_VALUE;
		for(int i=0;i<freq.size();i++) {
			if(high_freq == freq.get(i)){
				if(ele.get(i) < res) {
					res = ele.get(i);
				}
			}
		}
		
		
		System.out.println(res);
	}
}
