package Data_Structures;

import java.util.*;

public class Missing_Number {
	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 5};
		int n = arr.length;
		
		for(int i=0;i<n;i++) {
			boolean flag = false;
			for(int j=0;j<n;j++) {
				if((i+1) == arr[j]) {
					flag = true;
					break;
				}
				
			}
			if(flag == false) {
				System.out.println(i+1);
				break;
			}
		}
	}

}
