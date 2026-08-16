package stack;
import java.util.Stack;

public class ReverseStack {
	public static void reverseStack(Stack<Integer>s1, Stack<Integer>helper){
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Integer> stack = new Stack<>();
		Stack<Integer> helper = new Stack<>();
        int arr[] = {5,6,7,1,9,};
		
		for(int ele : arr) {
		stack.push(ele);
		}
		
		reverseStack(stack,helper);
		
		while( ! stack.empty()) {
			System.out.println(" "+stack.pop());
		}

	}

}
