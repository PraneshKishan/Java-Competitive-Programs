package problem_solving;

public class rect_overlapp_or_not {
	public static void main(String[] args) {
		int l1x = 0;
		int l1y = 10;
		int r1x = 10;
		int r1y = 0;
		
		int l2x = 5;
		int l2y = 5;
		int r2x = 15;
		int r2y = 0;
		
		if( (l2x > l1x && l2x < r1x) && (l2y < l1y && l2y >= r1y)) {
			System.out.println("Overlap");
		}
		else if( (r2x > l1x && r2x > r1x) && (r2y < l1y && r2y >= r1y)) {
			System.out.println("Overlap");
		}
		else {
			System.out.println("Does not overlap");
		}
	}

}
