package Data_Structures;

import java.util.*;

public class Reverse_vowels_in_string {
	public static void main(String[] args) {
		String str = "programming";
		int n = str.length();
		String ans = "";
		
		ArrayList<Character> vow_in_str = new ArrayList<>();
		ArrayList<Integer> vow_ind = new ArrayList<>();
		
		for(int i=0;i<n;i++) {
			char ch = str.charAt(i);
			if(isVowel(ch)) {
				vow_in_str.add(ch);
				vow_ind.add(i);
			}
		}
		
		ArrayList<Character> rev_vow_arr =  rev_arr(vow_in_str,vow_in_str.size());
		
		System.out.println("rev_vow_arr: "+rev_vow_arr);
		System.out.println("row_in_str: "+vow_in_str);
		int j=0;
		for(int i=0;i<n;i++) {
			System.out.println("i: "+i+"  j: "+j);
			if(i == vow_ind.get(j)) {
				System.out.println("n: "+n);
				
				ans += rev_vow_arr.get(j);
				System.out.println("ans: "+ans);
				System.out.println("vow_ind.size(): "+vow_ind.size());
				if(j <= vow_ind.size()-1) {
					if(j != vow_ind.size()-1) {
						j++;
					}
					
					
				}
//				j++;
				
			}
			else {
				ans += str.charAt(i);
			}
		}
		
		System.out.println("ans: "+ans);
	}
	
	static boolean isVowel(char c) {
		char[] vow = {'a','e','i','o','u'};
		boolean vow_ans = false;
		for(int i=0;i<vow.length-1;i++) {
			if(c == vow[i]) {
				vow_ans = true;
			}
		}
		return vow_ans;
	}
	
	static ArrayList<Character> rev_arr(ArrayList<Character> arr,int arr_len) {
		ArrayList<Character> ret_arr = new ArrayList<>();
		for(int i=arr_len-1;i>=0;i--){
			ret_arr.add(arr.get(i));
		}
		return ret_arr;
	}
}
