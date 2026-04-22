package Data_Structures;

import java.util.*;

public class Find_median_from_running_data_stream {
	public static void main(String[] args) {
//		int[] arr = {5, 15, 1, 3, 2, 8};
		int[] arr = {2,2,2,2};
		int n = arr.length;
		int[] output = new int[n];
		
		for(int i=0;i<n;i++) {
			ArrayList<Integer> stream = new ArrayList<>();
			for(int j=0;j<=i;j++) {
				stream.add(arr[j]);
			}
			int res = findMedian(stream,stream.size());
			output[i] = res;
		}
		
		for(int val:output) {
			System.out.print(val+" ");
		}
	}
	
	static int findMedian(ArrayList<Integer> stream_arr,int l) {
		Collections.sort(stream_arr);
		
		if(l%2 == 0) {
			int mid1 = (0 + (l-1))/2;
			int mid2 = (1 + (l-1))/2;
			int ans = (stream_arr.get(mid1) + stream_arr.get(mid2))/2;
			return ans;
		}
		else {
			int mid = (0 + (l-1))/2;
			int ans = stream_arr.get(mid);
			return ans;
		}
	}
}
