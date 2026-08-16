package othello;

public class Player {

	private String name;
	private char color;
	
	Player(String name,char color){
		
	}
	
	public void setName(String name) {
		if(!name.isEmpty()) 
		this.name = name;
		
	}
	public String getName() {
		 return this.name;
	}
	
	public void setcolor(char color) {
		if(color != '\0') 
		this.color = color;
		
	}
	public char getcolor() {
		 return this.color;
	}
}
