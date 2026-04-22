package DS_Algorithms;

import java.util.*;

public class Remove_adjacent_duplicates_Recursion {
	 static void removeUtil(StringBuilder str, int n){
	        // Index to store the result string
	        int k = 0;
	        System.out.println("k: "+k);
	        // Iterate over the string to remove adjacent
	        // duplicates
	        for (int i = 0; i < n; i++) {
	        	System.out.println("i: "+i);
	            // Check if the current character is the same as
	            // the next one
	            if (i < n - 1
	                && str.charAt(i) == str.charAt(i + 1)) {
	                // Skip all the adjacent duplicates
	                while (i < n - 1
	                       && str.charAt(i)
	                              == str.charAt(i + 1)) {
	                    i++;
	                }
	            }
	            else {
	                // If not a duplicate, store the character
	                str.setCharAt(k++, str.charAt(i));
	                System.out.println("k: "+k);
	            }
	        }

	        // Remove the remaining characters from the original
	        // string
	        str.setLength(k);
	        System.out.println("str: "+str+" str.length(); "+str.length());
	        System.out.println("k : "+k);
	        System.out.println("n: "+n);

	        // If any adjacent duplicates were removed,
	        // recursively check for more
	        if (k != n)
	            removeUtil(str, k);
	    }

	    // Function to initiate the removal of adjacent
	    // duplicates
	    static String rremove(String s){
	        StringBuilder str = new StringBuilder(s);

	        // Call the helper function
	        removeUtil(str, str.length());

	        // Return the modified string
	        return str.toString();
	    }

	    public static void main(String[] args){
	        String s = "geeksforgeek";
	        System.out.println(rremove(s));
	    }
	
}
