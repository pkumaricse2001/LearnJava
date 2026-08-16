package dynamic_Array;

class realDynamic{
	int arr[];
	int size ;
	
	realDynamic(int size){
		this.size = size;
		arr = new int [this.size];
	}
	
	//arr=new int [size];
	public void get() {
		int i =0;
		for(i = 0;i < arr.length;i++) {
			System.out.print(arr[i]);
		}
		
		if(i == this.size) {
			int in[]=increaseCap();
			
			for(int j =0;j<in.length;j++) {
				System.out.print(in[j]+" ");
			}
		}
	}
	
	public int[] increaseCap() {
		int []newArr = new int [arr.length*2];
		for(int i = 0;i<arr.length;i++) {
			newArr[i] = arr[i];
		}
		arr = newArr;
		return arr;

		}
	}
	



public class Practice {
	
	public static  void main(String[] args) {		
		//fst
		realDynamic d = new realDynamic(2);
		d.get();
		
		//second
		int arr[] = new int [2];
		arr[0]=12;
		arr[1]=13;
		
		for(int i = 0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		int arrNew[]=new int[arr.length*2];
		for(int i =0;i<arr.length;i++) {
			arrNew[i]=arr[i];
		}
		arr=arrNew;
		
		arr[2]= 14;
		arr[3]= 15;
		
		System.out.println();
		for(int i =0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}

		}
}

