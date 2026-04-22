package Data_Structures;

import java.util.*;

public class Check_if_sorted {
	public static void main(String[] args) {
		int[] arr = {10,20,40,30,50};
		int n = arr.length;
		boolean flag = false;
		
		for(int i=0;i<=n-2;i++) {
			if(arr[i] < arr[i+1]) {
				flag = true;
			}
			else {
				flag = false;
				break;
			}
		}
		if(flag) {
			System.out.println(true);
		}
		else {
			System.out.println(false);
		}
	}
}
