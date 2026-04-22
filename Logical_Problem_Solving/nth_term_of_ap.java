package problem_solving;

public class nth_term_of_ap {
	public static void main(String[] args) {
		int a1 = 1;
		int a2 = 3;
		int n = 10;
		
		int diff = a2 - a1;
		
		int[] arr = new int[n+1];
		arr[0] = 2;
		arr[1] = 3;
		
		for(int i=2;i<=n;i++) {
			arr[i] = arr[i - 1] + diff;
		}
		System.out.println("The "+n+"th term of the AP is "+arr[n-1]);
	}

}
