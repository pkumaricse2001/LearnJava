package dynamic_Array;

public class DynamicArrayUse {
	public static void main(String[] args) {
		DynamicArray d = new DynamicArray();
		
		for(int i=0;i<100;i++) {
			d.add(100+i);
		}
		      
			System.out.println(d.size());
			System.out.println(d.set(2,170)); //replace that element
			
			System.out.println(d.get(2));
			
			while(!d.isEmpty()) {// array empty nhi h
				System.out.print(d.removeLast());
				System.out.println("size -" +d.size());
			}
	}

}
