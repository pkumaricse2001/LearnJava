package CodingNinga.advString;

public class String_Buffer {
	public static void main(String[] args) {
		understandingStringbffr();
		
		moreundrsteng();
	}
	
	
	public static void understandingStringbffr() {
		String str = " java";
		System.out.print(str + " ");
		System.out.println(System.identityHashCode(str));
		str = str + "program";
		System.out.print(str + " ");
		System.out.println(System.identityHashCode(str));

		StringBuffer sb = new StringBuffer("hello");
		System.out.println(sb.length()); // 3
		System.out.println(sb.capacity());// default capacity is 16
           
		
		//reference is checking ==>both have soame
		System.out.println(System.identityHashCode(sb));
		sb.append("works");
		System.out.println(System.identityHashCode(sb));
//		     1199823423
//		     1199823423
		
	}
	
	public static void moreundrsteng() {
		String str = "";
		str = str + "program";
		System.out.println("-----------------");
		System.out.println(str);
		System.out.println(System.identityHashCode(str));
	}

}
