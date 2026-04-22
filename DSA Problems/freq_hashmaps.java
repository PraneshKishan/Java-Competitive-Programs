package Data_Structures;

import java.util.*;

public class freq_hashmaps {
	public static void main(String[] args) {
		int[] arr = {10,5,10,15,10,5};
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
	}

}
