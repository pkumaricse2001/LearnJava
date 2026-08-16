package LinkedList_CodingNinga;

import java.util.*;

class LinkedListUse{
	
	public static Node<Integer>creatLinkedList(){
		
		Node<Integer> n1 = new Node(10);
		Node<Integer> n2 = new Node(20);
		Node<Integer> n3 = new Node(30);
		Node<Integer> n4 = new Node(50);
		
	    n1.next = n2;
//	    System.out.println("n1  "+ n1 +" data " +n1.data +" next "+n1.next);
	    
	    n2.next = n3;
//	    System.out.println("n2  "+ n2 +" data " +n2.data +" next "+n2.next);
	    
	    n3.next = n4;
//	    System.out.println("n3  "+ n3 +" data " +n3.data +" next "+n3.next);
//	    
//	    System.out.println("n4  "+ n4 +" data " +n4.data +" next "+n4.next);
	    return n1;
		
	}
	
	public static void print(Node<Integer>head) { //argument is reference of fst node
		
		//fst method to print
//		System.out.println("    print    "+head);
//		System.out.println("    "+head.data+"    ");
//		System.out.println("    "+head.next+"     ");
//		System.out.println("    "+head.next.data+"  ");
//		System.out.println("    "+head.next.next.data+"  ");
//		System.out.println("    "+head.next.next.next.data+"  ");
		
		//2nd method to print
		while(head!=null) {
			System.out.println(head.data);
			head=head.next;
		}

	}
	
	public static void Incresed(Node<Integer>head) {
		Node<Integer> temp = head;
		while(temp!=null) {
			temp.data++;			
		    temp=temp.next;
		}
	}
	
	public static Node<Integer> takeInput() {//returning fst node thst is head of linkedList
		Scanner s = new Scanner(System.in);
		int data = s.nextInt();
		Node<Integer>head = null, tail = null; //nodes next ka value is null
		
		while(data != -1) {
			Node<Integer> currentNode = new Node<Integer>(data); //here node created   with value ;
			if(head == null) {
				head = currentNode; //only fst node ke next (ref) wali value 			
				tail = currentNode;
			} 
			
		    else {
//			   Node<Integer>tail = head;	
//			   while(tail.next != null) {+
//				tail = tail.next;
//			    }
			   
			    tail.next =  currentNode;
			    tail= tail.next;
			
		    } 
		
			data = s.nextInt();
	}
		return head;
}
}




public class NodeUse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Node <Integer>n1 = new Node<>(100);
//		System.out.println(n1); 
//		System.out.println(n1.data +"\n" +n1.next);
		
		//creatLinkedlist class
//		Node <Integer> head = LinkedListUse. takeInput();  //creatLinkedList();

//		LinkedListUse.Incresed(head);
//		LinkedListUse.print(head);
		
		Node <Integer> dumy = new Node<>(-1);
		Node <Integer> temp=dumy;
		//System.out.print(dumy == temp)	;			
	//	System.out.print(dumy +"dumy  /n"+temp +" temp ");
		temp.data = 100;
		System.out.print(dumy.data+"  dummy");
		
    }
}


	

