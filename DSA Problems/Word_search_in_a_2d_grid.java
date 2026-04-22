package Data_Structures;

import java.util.*;

public class Word_search_in_a_2d_grid {
	public static void main(String[] args) {
		char[][] mat = {{'T', 'E', 'E'}, {'S', 'G', 'K'}, {'T', 'E', 'L'}};
        String word = "GEEK";
        int n = mat.length;
        int m = mat[0].length;
		int strt_i = 0;
		int strt_j = 0;
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				if(mat[i][j] == word.charAt(0)) {
					strt_i = i;
					strt_j = j;
				}
			}
		}
		boolean final_ans = isExist(mat,word,strt_i,strt_j,0);
		System.out.println(final_ans);
	}
	
	public static boolean isExist(char[][] mat,String word,int pos_i,int pos_j,int i) {
		
		int n = mat.length;
        int m = mat[0].length;
        
        if(word.length() == i) {
        	return true;
        }
		if(pos_i < 0|| pos_i >= n || pos_j < 0 || pos_j >= m) {
			return false;
		}
		
		if(mat[pos_i][pos_j] == word.charAt(i)) {
			char temp = mat[pos_i][pos_j];
			mat[pos_i][pos_j] = '#';
			
			boolean res = isExist(mat,word,pos_i+1,pos_j,i+1) || isExist(mat,word,pos_i,pos_j+1,i+1) || isExist(mat,word,pos_i-1,pos_j,i+1) || isExist(mat,word,pos_i,pos_j-1,i+1);
			mat[pos_i][pos_j] = temp;
			return res;
		}
		return false;
	}
}
