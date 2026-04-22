package Data_Structures;

import java.util.*;

public class Permutstion_of_str_pranesh_way {

    static void recurPermute(int index, StringBuilder s, List<String> ans) {

        // Base Case
        if (index == s.length()) {
            ans.add(s.toString());
            return;
        }

        // Swap the current index with all possible indices and recur
        for (int i = index; i < s.length(); i++) {
            swap(s, index, i);
            recurPermute(index + 1, s, ans);
            swap(s, index, i); // backtrack
        }
    }

    // Swap characters at positions i and j
    static void swap(StringBuilder s, int i, int j) {
        char temp = s.charAt(i);
        s.setCharAt(i, s.charAt(j));
        s.setCharAt(j, temp);
    }

    // Function to find all permutations
//    static List<String> findPermutation(String s) {
//
//        // Stores the final answer
//        
//
//        
//
//        // Sort the resultant list
//       
//
//        return ans;
//    }

    public static void main(String[] args) {
        String s = "ABC";
        
        List<String> ans = new ArrayList<>();
        StringBuilder str = new StringBuilder(s);
        recurPermute(0, str, ans);
        
        Collections.sort(ans);
        for (String x : ans) {
            System.out.print(x + " ");
        }
    }
}
