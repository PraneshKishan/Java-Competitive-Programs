package Data_Structures;
import java.util.*;

public class Valid_parathesis_revision {
	public static void main(String[] args) {
		String str = "([{]})";
		int n = str.length();
		Deque<Character> stck = new ArrayDeque<>();
		
		for(int i=0;i<n;i++) {
			if(str.charAt(i) == '[' || str.charAt(i) == '{' || str.charAt(i) == '(') {
				stck.push(str.charAt(i));
			}
			else if(str.charAt(i) == ']') {
				char ele = stck.peek();
				if(ele == '[') {
					stck.pop();
				}
				else {
					stck.push(']');
				}
			}
			else if(str.charAt(i) == '}') {
				char ele = stck.peek();
				if(ele == '{') {
					stck.pop();
				}
				else {
					stck.push('}');
				}
			}
			else if(str.charAt(i) == ')') {
				char ele = stck.peek();
				if(ele == '(') {
					stck.pop();
				}
				else {
					stck.push(')');
				}
			}
		}
		
		if(stck.isEmpty()) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
	}
}
