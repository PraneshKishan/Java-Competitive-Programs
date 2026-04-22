package Data_Structures;

import java.util.*;

public class highest_and_lowest_freq {
	public static void main(String[] args) {
		int[] arr = {2,2,3,4,4,2};
		int n = arr.length;
		
		HashMap<Integer,Integer> mp = new HashMap<>();
		for(int i=0;i<n;i++) {
			int key = arr[i];
			int freq = 0;
			if(mp.containsKey(key)) {
				freq = mp.get(key);
			}
			freq++;
			mp.put(key, freq);
		}
		System.out.println(mp);
		int high = Integer.MIN_VALUE;
		int high_k = 0;
		int low = Integer.MAX_VALUE;
		int low_k = 0;
		for(int key:mp.keySet()) {
			int freq = mp.get(key);
			if(freq > high) {
				high = freq;
				high_k = key;
			}
			if(freq < low) {
				low = freq;
				low_k = key;
			}
		}
		System.out.println("High key: "+high_k+"  Low key: "+low_k);
	}
}
