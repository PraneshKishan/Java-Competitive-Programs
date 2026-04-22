package Data_Structures;
import java.util.*;

public class min_bracket_reversal_for_balanced {
	public static void main(String[] args) {
		String str = "{{";
		int s_len = str.length();
		
		if(s_len % 2 != 0) {
			System.out.println(-1);
		}
		else {
			Deque<Character> stck = new ArrayDeque<>();
			for(int i=0;i<str.length();i++) {
				if(str.charAt(i) == '}' && !stck.isEmpty()) {
					char ele = stck.peek();
					if(ele == '{') {
						stck.pop();
					}
					
					else {
						stck.push(str.charAt(i));
					}
				}
				else {
					stck.push(str.charAt(i));
				}
			}
			int new_len = stck.size();
			int n = 0;
			while(!stck.isEmpty() && stck.peek() == '{') {
				stck.pop();
				n++;
			}
			System.out.println(new_len/2+n%2);
		}
		
		
		
		
		
	}
}
