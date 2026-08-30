package backTracking;

public class Solutionuse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int maze[][] = { { 1, 1, 0 }, { 1, 1, 0 }, { 1, 1, 1 } };
		boolean ans = Solutions.ratInmaze(maze);
		System.out.println(ans);

		int n = 3, m = 3;
		char[][] board = {{'i', 'a', 'm'},{ 'p', 'u', 'j'}, {'a', 'c', 'o'}};
		boolean ans2 = Solutions.present(board, "puja", n, m);
		System.out.println(ans2);
		
		Solutions s = new Solutions();
		s.placeNQueens(4);
	}

}
