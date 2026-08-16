package queue;
import LinkedList_CodingNinga.Node ;

public class QueueLinkedlist <T> {
	
		private Node<T>front;
		private Node<T> rear;
		private int size;

		
		public QueueLinkedlist() {
           front = null;
           rear = null;
           size = 0;
		}
		
//		0(1)
		public int size() {
			return size;
          
		}

//		0(1)
		public void enqueue(T ele) {
	       Node<T>newnode = new Node<>(ele);
	       
	       if(size == 0) {
	       front = newnode;
	       rear =newnode;
	       }
	       else {
	       rear.next = newnode;
	       rear=newnode;
	       }
	       
	       size++;
		}

//		0(1)		
		public T dequeue() throws QueueEmptyException {
			
			if(size == 0) {
				throw  new QueueEmptyException ();
			}			
			
		    T ele = front.data;
		    front = front.next;
		    size--;
		    if(size == 0)
		    	rear = null;

            return ele;			
		}
//		0(1)		
		public boolean isEmpty()  {
            return size == 0;
		}
	}



