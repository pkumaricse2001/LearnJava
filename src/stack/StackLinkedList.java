package stack;

class Node<T>{
	T data;
	Node next;
	
	Node(T data){
		this.data = data;
		//this.next = null;
	}
}

public class StackLinkedList <T>{
	
private Node<T>head;
private int size;


public StackLinkedList() {
	head = null;  //initial
	size = 0;      // size
}

public int size(){
return size;
	}

public boolean isEmpty(){
  if(size == 0)
	  return true;
  else
  return false;
}

public void push( T ele){
	
	Node<T>newNode = new Node<T>(ele);
	newNode.next = head;
	head = newNode;
		
	size++;
}

public T top() throws StackEmptyException{
	if(head == null)
		throw new StackEmptyException();
	
	//otherwise
	return head.data;
}

public T pop() throws StackEmptyException{
	if(head == null)
		throw new StackEmptyException();
	
	//otherwise
	T temp = head.data;
    head = head.next;
    size--;
    return temp;
	
	
}
}
