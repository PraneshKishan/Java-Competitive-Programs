package problem_solving;
import java.util.*;

public class sum_of_n_no {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int sum = 0;
        for(int i=1;i<=n;i++){
        	sum = sum + i;
        }
        System.out.println(sum);
        scan.close();
	}
}

