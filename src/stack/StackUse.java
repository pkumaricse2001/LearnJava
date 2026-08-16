package stack;

class StackUsingArray{
	private int data[];
	private int topIndex;  // topmost index
	
    public StackUsingArray(int size){
        data= new int[size];
        topIndex=-1;
    }
	public StackUsingArray() {
		data = new int [2];
		topIndex = -1; // initial value of top is -1 bcz no element is stack
		
	}
	
    public int  size() {
    	
           int sz = topIndex +1;
           return sz;
	}
    
    public boolean isEmpty() {
    	if(topIndex == -1)
    		return true;
    	else
    		return false;
    		
	}
    
	public void push(int ele) throws StackFullException{
		
//		//if stack is full then give an exception
//		if(topIndex == data.length - 1) {  //here topindex points to last index of array
//			//throw exception
//			//StackFullException e = new StackFullException();
//			// throw e;
//		    throw new StackFullException();
//		}
		
		
		if(topIndex == data.length - 1)
			DoubleCap();
		
	    data[topIndex +1] = ele; 
	    topIndex++; 
	  
			  
	}
	  
//	o(n)
    private void DoubleCap() {
		// TODO Auto-generated method stub
    	System.out.println("dble capacity");
    	int temp[]= data;
    	
    	data= new int [temp.length * 2];
    	for(int i = 0;i<temp.length;i++) {
    		data[i] = temp[i];
    	}
		
	}

 //   o(1)
	public int top() throws StackEmptyException { 
    	if(topIndex == -1)
    		throw new StackEmptyException();
    	
    	//otherwise
    	return data[topIndex];
	}
 
//  	
    public int pop() throws StackEmptyException{   // remove element and return element that removed
    	if(topIndex == -1)   //if no element then how can remove
    		throw new StackEmptyException();  	
    	//other
    	int temp = data[topIndex];
    	topIndex--; //top pointer/index will decrase by one and point to one lesss;
    	return temp;
    }
    	
       

}

public class StackUse {

	public static void main(String[] args) throws StackFullException,StackEmptyException{
		// TODO Auto-generated method stub
          //array 
//		StackUsingArray stack = new StackUsingArray();	
		// LinkedList Using
		
		StackLinkedList<Integer> stack = new StackLinkedList<>();
		int arr[] = {5,6,7,8,9,};
		
		for(int i = 0;i<arr.length ;i++) {
			stack.push(arr[i]);
		}
		
		while( ! stack.isEmpty()) {
			System.out.println(stack .pop());
		}
//		stack.push(10);
//		System.out.println(stack.top());
//		
//		stack.size();
//		System.out.println(stack.isEmpty());
//		
//		stack.pop();
//		
//		
//		stack.size();
//		System.out.println(stack.isEmpty());
		//stack.pop();
	}

}
