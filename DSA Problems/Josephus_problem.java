package Data_Structures;

import java.util.*;

public class Josephus_problem {
	public static void main(String[] args) {
		int n = 5;
		int k = 2;
		int ind = 0;
		int i = 0;
		int count = 0;
		ArrayList<Integer> del = new ArrayList<>();
		boolean isDone = false;
		while(isDone == false) {
			int val = i % n;
//			System.out.println("val: "+val);
//			System.out.println("i before: "+i);
//			System.out.println(del);
			if(!del.contains(val)) {
//				System.out.println("first if running");
//				continue;
				count++;
				if(count == k) {
					del.add(val);
					ind++;
					count = 0;
				}
			}
//			else {
//				count++;
//				if(count == k) {
//					del.add(val);
//					ind++;
//					count = 0;
//				}
//			}
			if(del.size() == n-1) {
				isDone = true;
			}
			
			i++;
		}
		
//		System.out.println(del);
		int num = -1;
		for(int j=0;j<n;j++) {
			if(!del.contains(j)) {
				num = j+1;
			}
		}
		
		System.out.println(num);
	}
}
