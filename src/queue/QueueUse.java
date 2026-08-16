package queue;

public class QueueUse {
	public static void main(String[] args) throws QueueEmptyException {
//		QueueArray q = new QueueArray(2);
		QueueLinkedlist <Integer>q = new QueueLinkedlist<>();
		
		int[] arr = { 10, 20, 30, 40 , 60 };
		
		
		for (int ele : arr) {
			q.enqueue(ele);

//			try {
//				q.enqueue(ele);
//			} catch (QueueFullException e) {
//
//			}
		}
		while (!q.isEmpty()) {
			System.out.println(q.dequeue());
		}
	}
}
