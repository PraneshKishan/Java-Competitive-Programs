package Data_Structures;

import java.util.*;

public class Valid_parenthesis_using_stack {
	public static void main(String[] args) {
		String str = "([{]})";
		int n = str.length();
		boolean ans = ValidPara(str,n);
		System.out.println(ans);
	}
	static boolean ValidPara(String str,int n) {
		Deque<Character> stck = new ArrayDeque<>();
		
		for(int i=0;i<n;i++) {
			char ch = str.charAt(i);
			System.out.println("ch: "+ch);
			if(ch == '[' || ch == '{' || ch ==  '(') {
				stck.push(ch);
				System.out.println("Push Opening Braces: "+ch);
			}
			else if(ch == ']' || ch == '}' || ch ==  ')') {
				if(stck.isEmpty()) {
					return false;
				}
				char prev_ele = stck.peek();
				if(ch == ']' && prev_ele != '[' || ch == '}' && prev_ele != '{' && ch == ')' && prev_ele != '(') {
					return false;
				}
				stck.pop();
				System.out.println("pop open braces: "+ch);
			}
		}
		System.out.println(stck);
		return stck.isEmpty();
	}
}
