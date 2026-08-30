package backTracking;

import java.util.*;

public class Solutions {
	public static boolean sudoku(int matrix[][]) {

		return solvesu(matrix);
	}

	private static boolean solvesu(int[][] matrix) {
		// TODO Auto-generated method stub
		for (int i = 0; i < matrix.length; i++) {
			for (int j = 0; j < matrix[i].length; j++) {

				if (matrix[i][j] == 0) {

					for (int a = 1; a <= 9; a++) {
						if (isvalid(matrix, i, j, a)) {
							matrix[i][j] = a;

							if (solvesu(matrix)) {
								return true;
							} else
								matrix[i][j] = 0;
						}
					}
					return false;

				}

			}
		}
		return true;

	}

	private static boolean isvalid(int[][] matrix, int row, int col, int a) {
		// TODO Auto-generated method stub

		for (int i = 0; i < 9; i++) {
			if (matrix[row][i] == a) {
				return false;
			}
			if (matrix[i][col] == a) {
				return false;
			}
			if (matrix[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == a) {
				return false;
			}
		}

		return true;
	}

	public static List<List<String>> partitionOfString(String s) {
		// Write your code here.

		List<List<String>> ans = new ArrayList<>();

		helperPartitionOfString(s, 0, ans, new ArrayList<String>());
		return ans;
	}

	public static void helperPartitionOfString(String str, int idx, List<List<String>> ans, ArrayList<String> path) {

		if (idx == str.length()) {
			ans.add(new ArrayList<>(path));
			return;
		}

		for (int i = idx; i < str.length(); i++) {
			if (palindrome(str, idx, i)) {
				path.add(str.substring(idx, i + 1));
				helperPartitionOfString(str, i + 1, ans, path);
				path.remove(path.size() - 1);

			}
		}
	}

	private static boolean palindrome(String str, int start, int end) {
		// TODO Auto-generated method stub

		if (start >= end) {
			if (str.charAt(start++) != str.charAt(end++)) {
				return false;
			}
		}
		return true;
	}

	public static List<List<Integer>> combSum(int[] ARR, int B) {
		// Write your code here.
		Arrays.sort(ARR);
		List<List<Integer>> list = new ArrayList<>();

		helperCombSum(list, ARR, 0, B, new ArrayList<>());
		return list;
	}

	private static void helperCombSum(List<List<Integer>> ans, int[] arr, int idx, int target,
			ArrayList<Integer> list) {

		if (target == 0) {
			ans.add(new ArrayList<>(list));
			return;
		}

		for (int i = idx; i < arr.length; i++) {

			if (arr[i] == arr[i - 1])
				continue;

			list.add(arr[i]);

			helperCombSum(ans, arr, i, target - arr[i], list);

			list.remove(list.size() - 1);
		}

	}

	public static boolean reachDestination(int sx, int sy, int dx, int dy) {
		// Write your code here

		if (sx == dx && sy == dy) {
			return true;
		}
		if (sx > dx || sy > dy) {
			return false;
		}
		boolean ans1 = reachDestination(sx + sy, sy, dx, dy);
		boolean ans2 = reachDestination(sy, sx + sy, dx, dy);

		return ans1 || ans2;

	}

	public static void placeNQueens(int n) {

		int[][] board = new int[n][n];
		placeNQueenshelper(board, n, 0);
	}

	private static void placeNQueenshelper(int[][] board, int n, int row) {

		if (row == n) {
			Printboard(board, n);
			return;
		}
		for (int j = 0; j < n; j++) {
			if (isBoardSafe(board, row, j, n)) {
				board[row][j] = 1;
				placeNQueenshelper(board, n, row + 1);
				board[row][j] = 0;
			}
		}

	}

	private static boolean isBoardSafe(int[][] board, int row, int col, int n) {

		for (int r = row - 1; r >= 0; r--) {
			if (board[r][col] == 1) {
				return false;
			}
		}

		int c = col - 1;
		for (int r = row - 1; r >= 0 && c >= 0; r--, c--) {
			if (board[r][c] == 1) {
				return false;
			}

		}

		c = col + 1;
		for (int r = row - 1; r >= 0 && c < n; r--, c++) {
			if (board[r][c] == 1) {
				return false;
			}
		}

		return true;

	}

	private static void Printboard(int[][] board, int n) {
		int i = 0;
		while (i < n) {
			for (int j = 0; j < n; j++) {
				System.out.print(board[i][j] + " ");
			}
			i++;
		}

		System.out.println();
	}

	public static boolean present(char[][] board, String word, int n, int m) {
		// Write your code here.

		int[][] path = new int[n][m];

		boolean ans = false;
		for (int a = 0; a < n; a++) {
			for (int b = 0; b < m; b++) {
				if (word.charAt(0) == board[a][b]) {

					ans = helper(board, word, a, b, n, m, 0, path);
					if (ans != false) {
						return true;
					} // else
						// continue;
				}

			}
		}

		return ans;
	}

	public static boolean helper(char[][] board, String word, int i, int j, int n, int m, int s, int[][] path) {
		// Write your code here.
		if (s == word.length()) {
			return true;
		}

		if (i < 0 || i >= n || j < 0 || j >= m || path[i][j] == 1 || word.charAt(s) != board[i][j]) {
			return false;
		}
		path[i][j] = 1;

		boolean ans = (helper(board, word, i + 1, j, n, m, s + 1, path))
				|| (helper(board, word, i - 1, j, n, m, s + 1, path))
				|| (helper(board, word, i, j + 1, n, m, s + 1, path))
				|| (helper(board, word, i, j - 1, n, m, s + 1, path));

		path[i][j] = 0;
		return ans;
	}

	public static boolean ratInmaze(int[][] maze) {
		//
		int[][] path = new int[maze.length][maze.length];
		return solveMaze(maze, 0, 0, path);

	}

	public static boolean solveMaze(int[][] maze, int i, int j, int[][] path) {

		// check cell (i,j) is valid or not
		int n = maze.length - 1;

		if (i < 0 || i > n || j < 0 || j > n || maze[i][j] == 0 || path[i][j] == 1) {
			return false;
		}

		// include cell in current path
		path[i][j] = 1;

		if (i == n && j == n) {
			return true;
		}

		// explore cell in all direction;
		if (solveMaze(maze, i - 1, j, path)) {
			return true;
		}
		if (solveMaze(maze, i, j + 1, path)) {
			return true;
		}
		if (solveMaze(maze, i + 1, j, path)) {
			return true;
		}
		if (solveMaze(maze, i, j - 1, path)) {
			return true;
		}

		return false;
	}

//

	static void ratInAMazePrint(int maze[][], int n) {
		/*
		 * Your class should be named Solution. Write your code here
		 */
		// ArrayList<Integer> arr = new ArrayList<>();
		int[][] path = new int[n][n];
		boolean ans = solveMazePrint(maze, 0, 0, path);
		return;
	}

	private static boolean solveMazePrint(int[][] maze, int i, int j, int[][] path) {

		// check cell (i,j) is valid or not
		int n = maze.length - 1;

		if (i < 0 || i > n || j < 0 || j > n || maze[i][j] == 0 || path[i][j] == 1) {
			return false;
		}

		// include cell in current path
		path[i][j] = 1;

		if (i == n && j == n) {
			for (int a = 0; a <= n; a++) {
				for (int b = 0; b <= n; b++) {
					System.out.print(maze[a][b]);

				}
				path[i][j] = 0;
			}
			System.out.println();
			return true;
		}

		if (solveMaze(maze, i - 1, j, path)) {
			return true;
		}
		if (solveMaze(maze, i, j + 1, path)) {
			return true;
		}
		if (solveMaze(maze, i + 1, j, path)) {
			return true;
		}
		if (solveMaze(maze, i, j - 1, path)) {
			return true;
		}
		return false;
	}

}