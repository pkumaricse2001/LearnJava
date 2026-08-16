package ticTacToe;

public class Players {
	///////////structure//////////////
	
	private String players;
	private char symbol;
	
	public Players(String players,char symbol) {
		setname(players);
		setsymbol(symbol);
				
	}
	
	public void setname(String name) {
		if(name. isEmpty())
		this.players = name;
	}
	
	public String getname() {
		return this.players;
	}

	public void setsymbol(char symbol) {
		if(symbol != '\0');
		this.symbol = symbol;
	}
	
	public char getsymbol() {
		return this.symbol;
	}
	
}
