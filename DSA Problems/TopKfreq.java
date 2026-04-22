package Data_Structures;

import java.util.*;

public class TopKfreq {
	public static void main(String[] args) {
		int[] arr = {7, 10, 11, 5, 2, 5, 5, 7, 11, 8, 9};
		int n = arr.length;
		int k = 4;
		
		ArrayList<Integer> ele = new ArrayList<>();
		ArrayList<Integer> fr = new ArrayList<>();
		ArrayList<Integer> res = new ArrayList<>();
		ArrayList<TopKfreq_data> obj_arr = new ArrayList<>();
		
		for(int i=0;i<n;i++) {
//			System.out.println("i: "+i);
			if(ele.contains(arr[i])== false) {
				TopKfreq_data freqele = new TopKfreq_data();
				int count = 0;
				ele.add(arr[i]);
				freqele.value = arr[i];
//				System.out.println("freqele.value: "+freqele.value);
				for(int j=0;j<n;j++) {
					if(arr[i] == arr[j]) {
						count++;
					}
				}
				freqele.freq = count;
				
				obj_arr.add(freqele);
			}
		}
		
		for(int i=0;i<obj_arr.size();i++) {
			fr.add(obj_arr.get(i).freq);
			System.out.println("Value: "+obj_arr.get(i).value+" frequency: "+obj_arr.get(i).freq);
		}
		System.out.println(fr);
		Collections.sort(fr,Collections.reverseOrder());
		System.out.println(fr);
		
		for(int i=0;i<fr.size();i++) {
			for(int j=0;j<obj_arr.size();j++) {
				if(obj_arr.get(j).freq == fr.get(i)) {
					res.add(obj_arr.get(j).value);
				}
			}
		}
		System.out.println("res: "+res);
	}
}
