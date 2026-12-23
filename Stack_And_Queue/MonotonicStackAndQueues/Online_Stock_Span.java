package Stack_And_Queue.MonotonicStackAndQueues;

import java.util.Arrays;
import java.util.Stack;

public class Online_Stock_Span {

//    according to leetcode
	private Stack<int[]> stack;

	public void StockSpanner() {
		stack = new Stack<>();
	}

	public int next(int price) {
		int span = 1;
		while (!stack.isEmpty() && price >= stack.peek()[0]) {
			span += stack.pop()[1];
		}
		// in the stack we have to store the price and span
		stack.push(new int[] { price, span });
		return span;
	}

//    general question is this
	public int[] calculateSpan(int[] prices) {
		int n = prices.length;
		int[] spans = new int[n];
//        store the price and index;
		Stack<int[]> stack = new Stack<>();

		for (int i = 0; i < n; i++) {
			while (!stack.isEmpty() && prices[i] >= stack.peek()[0]) {
				stack.pop();
			}
			if (stack.isEmpty()) {
				spans[i] = i + 1;
			} else {
				int[] temp = stack.peek();
				spans[i] = i - temp[1];
			}
			stack.push(new int[] { prices[i], i });
		}
		return spans;
	}

	public static void main(String[] args) {
		int[] prices = { 100, 80, 60, 70, 60, 75, 85 };
		Online_Stock_Span obj = new Online_Stock_Span();
		System.out.println(Arrays.toString(obj.calculateSpan(prices)));
	}
}
