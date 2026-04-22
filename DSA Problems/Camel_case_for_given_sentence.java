package Data_Structures;
import java.util.*;
public class Camel_case_for_given_sentence {
	public static void main(String[] args) {
		String s = "i got intern at geeksforgeeks";
		int n = s.length();
		StringBuilder ans = new StringBuilder();
		boolean prev_space = false;
		
		for(int i=0;i<n;i++) {
			if(s.charAt(i) == ' ') {
				prev_space = true;
				continue;
			}
			else {
				if(prev_space == true) {
					char UC_char = Character.toUpperCase(s.charAt(i));
					ans.append(UC_char);
					prev_space = false;
				}
				else {
					ans.append(s.charAt(i));
				}
			}
		}
		
		System.out.println(ans);
	}
}
