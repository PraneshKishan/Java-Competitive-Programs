package Data_Structures;

import java.util.*;

public class Stock_buy_sell_profit {
	public static void main(String[] args) {
		int[] prices = {100, 180, 260, 310, 40, 535, 695};
		int n = prices.length;
		int profit = 0;
		
		for(int i=1;i<n;i++) {
			if(prices[i-1] < prices[i]) {
				int pr = profitCalc(prices[i],prices[i-1]);
				profit += pr;
			}
		}
		
		System.out.println(profit);
	}
	
	static int profitCalc(int x,int y) {
		int res = x - y;
		return res;
		
	}
}
