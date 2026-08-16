package hashMap;

import java.util.HashMap;
import java.util.Set;

public class InbuiltMapUse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String,Integer>map = new HashMap<>();
		
		//insrt
		
		map.put("india",1);
		map.put("china",1);
		
		if(map.containsKey("india")) {
			System.out.println("map is exist india");
		}
		if(map.containsKey("US")) {
			System.out.println("map is exist us");
		}
		
		//get value
		int v = map.get("india");
		System.out.println(v);
		
		int v1 = 0;
		if(map.containsKey("US")){
			v1 = map.get("US");
		}
		System.out.println(v1);
		
		
		//removing   //secnd
		//map.remove("china");
		
		//checking //fst
		if(map.containsKey("china")) {
			System.out.println("map has china");
			
			//iterate	
			Set<String>keys = map.keySet();
			for(String s: keys) {
				System.out.println(s);
			}
		}
	}

}
