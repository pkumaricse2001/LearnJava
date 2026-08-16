package othello;

public class Board {
	private char board[][];
	private int boardsize = 8;
	
	
	public Board(char p1color,char p2color) {
		board = new char [boardsize][boardsize]; //2d array	
	}

}
