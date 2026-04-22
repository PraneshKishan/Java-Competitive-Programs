package problem_solving;
import java.util.*;

public class reverse_digit_of_number {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		
		while(n>0) {
			int digit = n % 10;
			System.out.print(digit);
			n = n / 10;
		}
		
	}

}
