package Data_Structures;

import java.util.*;

public class Multiply_large_numbers_represented_as_str {
	public static void main(String[] args) {
		String s1 = "23958233";
		String s2 = "5830";
		int n1 = s1.length();
		int n2 = s2.length();
//		System.out.println("n1: "+n1+"  n2: "+n2);
		if(n1 == 0 || n2 == 0) {
			System.out.println(0);
		}
		else {
			String[] mul_vals = calc_mul_val(s1,s2,n1,n2);
			String answer = addition(mul_vals,mul_vals.length);
			
			for(String val:mul_vals) {
				System.out.print(val+" ");
			}
			
			System.out.println();
			for(int i=answer.length()-1;i>=0;i--) {
				System.out.print(answer.charAt(i)+" ");
			}
		}
		
		
//		
		
		
		
		
	}
	
	public static String[] calc_mul_val(String s1, String s2, int n1, int n2) {
		String[] mul_arr = new String[n2];
		
		for(int i=(n2-1);i>=0;i--) {
//			System.out.println("i: "+i);
			String rev_str_num = "";
			char carry = '0';
			
//			System.out.println("i_carry outside: "+i_carry);
			for(int j=(n1-1);j>=0;j--) {
//				System.out.println("j: "+j);
				char c1 = s2.charAt(i);
				char c2 = s1.charAt(j);
				int v1 = c1 - '0';
				int v2 = c2 - '0';
				int i_carry =Character.getNumericValue(carry);
				int mul = (v1 * v2) + i_carry;
//				System.out.println("mul: "+mul);
				String str_mul = String.valueOf(mul);
				
				if(mul < 10) { //Single digit
					rev_str_num += str_mul;
					carry = '0';
				}
				else if(mul > 9) { //Double digit
					rev_str_num += str_mul.charAt(str_mul.length() - 1);
					carry = str_mul.charAt(0);
				}
//				System.out.println("i_carry: "+i_carry);
				if(j == 0) {
					if(carry != '0') {
						rev_str_num += carry;
					}
					
					
				}
			}
			String str_num = "";
//			
			for(int k=(rev_str_num.length() - 1);k>=0;k--) {
				str_num += rev_str_num.charAt(k);
			}
			int place = (n2-1) - i;
			for(int k=0;k<place;k++) {
				str_num += '0';
			}
//			System.out.println("str_num: "+str_num);
			mul_arr[place] = str_num;
			
		}
		return mul_arr;
	}
	
	public static String addition(String[] mul_vals, int n) {
		int big_len = Integer.MIN_VALUE;
		for(int i=0;i<n;i++) {
			if(mul_vals[i].length() > big_len) {
				big_len = mul_vals[i].length();
			}
		}
		String[] temp_mul_vals = new String[n];
		
		for(int i=0;i<n;i++) {
			int curr_len = mul_vals[i].length();
			int diff = big_len - curr_len;
			String temp_mul_str = "";
			for(int j=0;j<diff;j++) {
				temp_mul_str += '0';
			}
			temp_mul_str += mul_vals[i];
			temp_mul_vals[i] = temp_mul_str;
		}
		
		
		String carry = "0";
		String total_add = "";
		for(int i=(big_len-1);i>=0;i--) {
			
			int col_add = 0;
			for(int j=0;j<n;j++) {
				
				String mul_res = temp_mul_vals[j];
				char mul_res_ch = mul_res.charAt(i);
				int mul_res_dig = Character.getNumericValue(mul_res_ch);
				col_add += mul_res_dig;
			}
			int i_carry = Integer.parseInt(carry);
			col_add += i_carry;
			String str_col_add = String.valueOf(col_add);
			if(col_add < 10) {
				total_add += str_col_add;
				carry = "0";
			}
			else if(col_add > 9){
				total_add += str_col_add.charAt(str_col_add.length()-1);
				carry = String.valueOf(str_col_add.charAt(0));
			}
			
			if(!carry.equals("0")) {
				total_add += i_carry;
			}
			
		}
		
		
		return total_add;
		
	}
	
}
