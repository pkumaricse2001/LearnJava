package ticTacToe;

public class Board {
	private char board [][];
	private int boardsize=3;
	private char p1Symbol,p2Symbol;
	private int count;
	private static final char EMPTY =' ';
	
	public Board (char p1Symbol,char p2Symbol) {
		board = new char[boardsize][boardsize];
		for(int i =0;i<boardsize;i++) {
			for(int j =0;j< boardsize;j++) {
				board[i][j] = EMPTY;
			}
		}
		this.p1Symbol = p1Symbol;
		this.p2Symbol = p2Symbol;
	}

}
