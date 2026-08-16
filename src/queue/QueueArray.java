package queue;

public class QueueArray {
	private int size;
	private int front;
	private int rear;// index of ele of front
	private int[] Q;

	public QueueArray(int size) {
		Q = new int[size];
		front = -1;
		rear = -1;
	}

	public QueueArray() {
		Q = new int[5];
		front = -1;
		rear = -1;
	}

	public int size() {
		return size;
	}

	public void enqueue(int ele)  {
		if (size == Q.length) {
			// throw new QueueFullException();
			doubleCap();

		}
		if (size == 0) {
			front++;

		}
//		rear++;
//		if(rear == Q.length) {
//			rear = 0;
//		}
		// alternate
		rear = (rear + 1) % Q.length;

		Q[rear] = ele;
		size++;

	}

	private void doubleCap() {
		// TODO Auto-generated method stub
//		
//		int temp[]= Q;
//		Q = new int [2*Q.length];
//		int idx=0;
//		for (int i = front; i < temp.length; i++) {
//			Q[idx++] = temp[i];
//		}
//		
//		for(int i = 0 ; i < front ; i++) {
//			Q [idx++]=temp[i];			
//		}
		int[] temp = new int[2 * Q.length];
		int idx=0;
		for (int i = front; i < Q.length; i++) {
			temp[idx++] = Q[i];
		}
		
		for(int i = 0 ; i < front-1 ; i++) {
			temp [idx++]=Q[i];			
		}
		Q = temp;
		front = 0;
		rear = idx - 1;

	}

	public int front() throws QueueEmptyException {
		if (size == 0) {
			throw new QueueEmptyException();
		}

		return Q[front];
	}

	public int dequeue() throws QueueEmptyException {
		if (size == 0) {
			throw new QueueEmptyException();
		}

		int ele = Q[front];
		front++;

		if (front == Q.length) {
			front = 0;
		}
		size--;

		if (size == 0) {
			front = -1;
			rear = -1;
		}
		return ele;

	}

	public boolean isEmpty() {
		if (size == 0)
			return true;
		else
			return false;
	}

}
