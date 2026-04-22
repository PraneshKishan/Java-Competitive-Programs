package problem_solving;
import java.util.*;
public class sum_of_digits {
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the value of n: ");
		int n = scan.nextInt();
		int sum = 0;
		
		while(n > 0) {
			int dig = n % 10;
			sum += dig;
			n = n / 10;
		}
		System.out.println(sum);
		
		
	}
	
	
}
