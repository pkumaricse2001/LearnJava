package generics;

public class Pair<S,I>{   //here T is string type
	private S first; // not an object untill its msde
	private I second;
	
	public Pair() {
		
	}
	
	public Pair(S first,I second) {

		this.first= first;
		this.second = second;
	}
	
		
		public S getFirst() {
			return first;
		}
		public void setFirst(S first) {
			this.first = first;
		}
		
		public I getSecond() {
			return second;
		}
		
		public void setSecond(I second) {
			this.second= second;
		}
		
	}


