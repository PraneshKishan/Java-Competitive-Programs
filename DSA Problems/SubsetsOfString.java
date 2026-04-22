package Data_Structures;

import java.util.ArrayList;
import java.util.List;

public class SubsetsOfString {

    /**
     * Finds and prints all subsets (subsequences) of a given string.
     *
     * @param input the original string.
     */
    public static void findAllSubsets(String input) {
        List<String> result = new ArrayList<>();
        generateSubsetsRecursive(input, "", 0, result);
        System.out.println("All subsets for \"" + input + "\": " + result);
    }

    /**
     * The recursive helper function.
     *
     * @param input the original string.
     * @param currentSubset the subset being built so far.
     * @param index the current index in the input string being considered.
     * @param result the list to store the final subsets.
     */
    private static void generateSubsetsRecursive(String input, String currentSubset, int index, List<String> result) {
        // Base Case: when the index reaches the length of the input string, 
        // we have processed all characters. Add the current subset to the result.
        if (index == input.length()) {
        	System.out.println("curr_ss: "+currentSubset);
            result.add(currentSubset);
            return;
        }

        // Recursive Step 1: Exclude the current character
        // We move to the next index without adding the current character to the subset.
        System.out.println("Recursive step 1");
        generateSubsetsRecursive(input, currentSubset, index + 1, result);

        // Recursive Step 2: Include the current character
        // We move to the next index, appending the current character to the subset.
        System.out.println("Rec stpe 2");
        System.out.println("currentSubse: "+currentSubset);
        generateSubsetsRecursive(input, currentSubset + input.charAt(index), index + 1, result);
    }

    public static void main(String[] args) {
        findAllSubsets("abc");
    }
}
