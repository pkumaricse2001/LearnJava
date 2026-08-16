package queue;
import java.util.LinkedList;
import java.util.Queue;
public class QueuesCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         
		Queue<Integer>qu = new LinkedList<Integer>();
		qu.add(90);
		qu.add(00);
		System.out.println(qu.size());
		System.out.println(qu.peek());
		System.out.println(qu.poll());
		System.out.println(qu.size());
	}

}
