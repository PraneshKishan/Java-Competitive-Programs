package DS_Algorithms;

import java.util.*;

public class Word_break {
	public static void main(String[] args) {
		String s = "ilikemangoes";
		String[] dict = {"i","like","gfg"};
		boolean ans = isWord(s,0,"",dict,false);
		System.out.println("ans: "+ans);
	}
	
	public static boolean isWord(String s,int i,String w, String[] dict,boolean isPre) {
//		System.out.println("i: "+i);
		if(i == s.length()) {
			return isPre;
		}
		if(isPre == true) {
			w = "";
		}
		w += s.charAt(i);
//		System.out.println("w: "+w);
		isPre = isPresent(w,dict);
//		System.out.println("isPre: "+isPre);
		return isWord(s,i+1,w,dict,isPre);
	}
	public static boolean isPresent(String w,String[] dict) {
		boolean preRes = false;
		for(String val:dict) {
			if(val.equals(w)) {
				preRes = true;
				break;
			}
		}
		return preRes;
	}
}
