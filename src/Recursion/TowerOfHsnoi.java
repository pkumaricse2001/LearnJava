package Recursion;

public class TowerOfHsnoi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		towerOfHanoi(1, "S", "H", "D");
		System.out.println();
		towerOfHanoi(2, "S", "H", "D");
		System.out.println();
		towerOfHanoi(3, "S", "H", "D");
	}
	public static void towerOfHanoi(int n, String source, String helper, String destination) {
		if(n == 1) {
			System.out.println(n + " : " + source + " ---> " + destination);
			return;
		}
		towerOfHanoi(n-1, source, destination, helper);
		System.out.println(n + " : " + source + " ---> " + destination);
		towerOfHanoi(n-1, helper, source, destination);
	}
	
	public static int towerOfHanoi1(int n, String source, String helper, String destination) {
		if(n == 1) {
			System.out.println(n + " : " + source + " ---> " + destination);
			return 1;
		}
		int count = towerOfHanoi1(n-1, source, destination, helper);
		System.out.println(n + " : " + source + " ---> " + destination);
		count += 1;
		count += towerOfHanoi1(n-1, helper, source, destination);
		return count;
	}
	
}
