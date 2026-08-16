package dynamic_Array;

public class DynamicArray {
	
	private int [] data;//its just a reference of that array
	private int nextElementIndex; //were we inseri next element from 1 index an array
	public DynamicArray() {
		data = new int[5]; //now array made
	}
	
	
	// size of anary will number of element inserted into an array
	public int size() {
		return nextElementIndex;
	}
	public int get(int i) {  //get that element on that index
		if(i<nextElementIndex) {
	
			return data[i];
		}
		//throw an errow
		return -1;
	}
	public boolean isEmpty() {
		return nextElementIndex==0;
	}
	public void add(int elem) {
		if(nextElementIndex == data.length) {
			doubleCapacity();//will inceeses capcity of array
		}
		data[nextElementIndex]= elem;
		nextElementIndex++;
		
	}
	public int set(int i,int elem) {
		return data[i]=elem;
		
	}
	public int removeLast() {
		if(nextElementIndex == 0)
			return -1;
		int temp = data[nextElementIndex -1];
		nextElementIndex--; // 
		//return the element which is removed
		return temp;
		
	}
	private void doubleCapacity() {
		int temp[]=data; //storing the old array reference in temp
		data= new int[2*temp.length];//again making array with new size
		
	}

}
