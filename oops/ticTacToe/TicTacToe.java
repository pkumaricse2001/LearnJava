package ticTacToe;
//import java.util.*;
//
public class TicTacToe {
	private Players player1,player2;
	private Board board;
	private int numPlayers;
	
//	
//	public static void main(String args[]) {
//		TicTacToe t = new TicTacToe();
//		t.startGame();
	}
//	public void startGame() {
//	//	Take players Input
//		Scanner s = new Scanner(System.in);
//		numPlayers++;
//		player1 = takePlayerInput(++numPlayers);
//		player2 = takePlayerInput(++numPlayers);
//		
//		while(player1.getsymbol() == player2.getsymbol()) {
//			System.out.println("symbol already taken");
//			player2.setsymbol(s.next().charAt(0));
//		}
//	//	create the board
//		
//		board = new Board(player1.getsymbol(),player2.getsymbol());
//		
//	//	play the game
//		boolean player1Turn= true;
//		while() {
//			if(player1Turn) {
//				System.out.println("Player  1 -"+player1.getname()+"s turn");
//				System.out.println("enter x: ");
//				int x = s.nextInt();
//				System.out.println("enter y: ");
//				int y = s.nextInt();
//				
//				int status =board.move(player1.getsymbol(), x, y);
//				if(status == 5 ) {
//					System.out.println("invalid move ; try again");
//				}
//			    else {
//				player1Turn = false;
//			    }
//				
//		 } 
//			else {
//				System.out.println("Player  2 -"+player2.getname()+"s turn");
//				System.out.println("enter x: ");
//				int x = s.nextInt();
//				System.out.println("enter y: ");
//				int y = s.nextInt();
//				
//				int status =board.move(player1.getsymbol(), x, y);
//				if(status == 5 ) {
//					System.out.println("invalid move ; try again");
//				}
//			    else {
//				player1Turn = true;
//			    }
//			}
//	}
//		
//			
//		
//	
//	
//	private Players takePlayerInput(int num) {
//		Scanner s = new Scanner(System.in);
//			System.out.println("enter player"+num+"name: ");
//			String name = s.nextLine();
//			System.out.println("enter player "+ num+"symbol: ");
//			char symbol = s.next().charAt(0);
//			Players p = new Players(name,symbol);
//			return p;
//		}
//	}
//	
//
//
