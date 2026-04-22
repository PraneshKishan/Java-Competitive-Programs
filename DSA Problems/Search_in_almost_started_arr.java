package Data_Structures;

import java.util.*;

public class Search_in_almost_started_arr {
	public static void main(String[] args) {
//        int[] arr = {10,3,40,20,50,80,70};
		int[] arr = {10, 3, 40, 20, 50, 80, 70};
        int n = arr.length;
        int[] s_arr = new int[n];
        int target = 90;
        for(int i=0;i<n;i++){
            s_arr[i] = arr[i];
        }
        Arrays.sort(s_arr);
        
//        for(int val:s_arr){
//            System.out.print(val+" ");
//        }
        int low = 0;
        int high = n-1;
        int ind = -1;
        int final_ind = -1;
        while(low < high) {
        	int mid = (low + high) / 2;
        	
        	if(s_arr[mid] == target) {
        		ind = mid;
        		break;
        	}
        	else if(target < s_arr[mid]) {
        		high = mid-1;
        	}
        	else if(target > s_arr[mid]) {
        		low = mid+1;
        	}
        }
        
        if(ind != -1) {
        	if(arr[ind] == target) {
            	final_ind = ind;
            }
            else if(arr[ind-1] == target) {
            	final_ind= ind - 1;
            }
            else if(arr[ind+1] == target) {
            	final_ind = ind+1;
            }
        }
        
        
        System.out.println(final_ind);
        
        
    }
	
}
