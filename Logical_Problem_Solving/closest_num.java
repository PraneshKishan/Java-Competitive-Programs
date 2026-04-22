package problem_solving;
import java.util.*;

public class closest_num {
	public static void main(String[] args) {
//		Scanner scan = new Scanner(System.in);
		int val = 1;
		boolean closest = false;
//		int n = scan.nextInt();
//		int m = scan.nextInt();
		int n = 31;
		int m = 6;
		System.out.println("n: "+n);
		System.out.println("m: "+m);
		
		if( n % m == 0) {
			System.out.println(m+"is the closest to "+n);
		}
		
		else {
			while(closest = true) {
				if((n+val) % m == 0) {
					closest = true;
					System.out.println(n+val+" is closest to "+m);
				}
				else if((n-val) % m == 0) {
					closest = true;
					System.out.println(n-val+" is closest to "+m);
				}
				else {
					val++;
				}
				
				if(closest = true) {
					break;
				}
			}
		}
	}

}
