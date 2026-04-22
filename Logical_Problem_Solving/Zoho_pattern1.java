package problem_solving;

import java.util.*;

public class Zoho_pattern1 {
	public static void main(String[] args) {
		int n = 25; //5x5
		int num = 1;
		int l = (int) Math.sqrt(n);
		
		int[][]arr = new int[l][l];
		
		for(int i=0;i<l;i++) {
			if(i%2 == 0) {
				for(int j=0;j<l;j++) {
					arr[i][j] = num;;
					num++;
				}
			}
			else {
				for(int j=l-1;j>=0;j--) {
					arr[i][j] = num;
					num++;
				}
			}
			
		}
		for(int i=0;i<l;i++) {
			for(int j=0;j<l;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}
	
	
}
