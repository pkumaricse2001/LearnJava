package generics;

public class pairUse {

	public static  void main(String [] args) {
//pinner is inner fst ka fst and 2nd
		Pair <String,Integer>pInner = new Pair<String,Integer>("av",100);
		Pair<Pair<String,Integer>,String>p = new Pair<>();
		p.setFirst(pInner);
	    System.out.println(p.getFirst());//give full addess
	    System.out.println(p.getFirst().getFirst());
	    System.out.println(p.getFirst().getSecond());
				
		
//	//	Pair<String,Integer>p = new Pair<String,Integer>();
//		System.out.println(p.getFirst());
//	//	p.setSecond(23);
//		System.out.println(p.getSecond());
		
//		Pair <String> p=new Pair<>();
//		p.setFirst("asd");
//		System.out.println(p.getFirst()+" "+p.getSecond());
////		int i = 10;
////    	Integer i1=10;
////		Pair p = new Pair(10,20);
////		System.out.print(p.getFirst()+" "+p.getSecond());
////		PairString ps = new PairString("aa ","bb");
////		PairDouble pd = new PairDouble("aa ","bb");
		
		
//		Pair<String> ps = new Pair<String>("ss","aa");
//		System.out.println(ps.getFirst()+" "+ps.getSecond());
//		ps.setFirst("xyz");
//		
//		Pair<Integer>p1= new Pair<Integer>(10,20);
//		System.out.println(p1.getFirst()+" "+p1.getSecond());
//		
//		Pair<Double>pd= new Pair<Double>(10.9,20.8);
//		System.out.print(pd.getFirst()+" "+pd.getSecond());
	}
}
