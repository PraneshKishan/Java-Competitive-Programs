package problem_solving;
import java.util.*;

public class numbers_with_exactly_3_divisors {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int n = scan.nextInt();
		int count = 0;
		for(int i=1;i<=n;i++) {  
			int countdiv = 0;    
			for(int j=1;j<=i;j++) { 
				if(i % j == 0) { 
					countdiv++;
				}
			}
			if(countdiv == 3) {
				count++;
			}
		}
		System.out.println(count);
		
	}
	
}
