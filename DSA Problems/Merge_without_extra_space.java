package DS_Algorithms;

public class Merge_without_extra_space {
	public static void main(String[] args) {
		int[] a = {1, 5, 9, 10, 15, 20};
		int[] b = {2, 3, 8, 13};
		int n = a.length;
		System.out.println("n: "+n);
		int m = b.length;
		System.out.println("m: "+m);
		int[] c = new int[n+m];
		
		for(int i=0;i<n;i++) {
			c[i] = a[i];
		}
		
		for(int j=0;j<m;j++) {
			c[n+j] = b[j];
		}
		
		bubble_sort(c,c.length);
		for(int val:c) {
			System.out.print(val+" ");
		}
		System.out.println();
		
		for(int i=0;i<n;i++) {
			a[i] = c[i];
		}
		int ind = n;
		for(int j=0;j<m;j++) {
			b[j] = c[ind++];
		}
		
		for(int val:a) {
			System.out.print(val+" ");
		}
		System.out.println();
		
		for(int val:b) {
			System.out.print(val+" ");
		}
		
	}
	
	
	
	
	public static void bubble_sort(int[] arr,int n) {
		for(int i=0;i<n;i++) {
			for(int j=0;j<n-i-1;j++) {
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
	}

}
