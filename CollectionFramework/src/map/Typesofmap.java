package map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Typesofmap {

	public static void main(String[] args) {
		
		//follow every step of set but it store data in KEY-VALUE pair
		//read setType class just assume key only understanding purpose other things are same
		Map<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(5,"sss");
		hm.put(9,"bbb");
		hm.put(1,"ccc");
		hm.put(3,"aaa");
		hm.put(8,"aaa");
		hm.put(5,"mmm");
		hm.put(null,"aaa");
		hm.put(null,null);
		System.out.println(hm);
		System.out.println(hm.containsKey(1));
		System.out.println(hm.containsValue("sss"));          //false because mmm replace sss at 5 key
		System.out.println(hm.isEmpty());
		System.out.println(hm.size());
		hm.remove(null);
		System.out.println(hm);
		
		Map<Integer,String> lhm = new LinkedHashMap<Integer, String>();
		//it follow insertion order 
		lhm.put(5,"sss");
		lhm.put(9,"bbb");
		lhm.put(1,"ccc");
		lhm.put(3,"aaa");
		lhm.put(8,"aaa");
		lhm.put(5,"mmm");
		lhm.put(null,"aaa");
		lhm.put(null,null);
		System.out.println(lhm);
		System.out.println(lhm.containsKey(1));
		System.out.println(lhm.containsValue("sss"));          //false because mmm replace sss at 5 key
		System.out.println(lhm.isEmpty());
		System.out.println(lhm.size());
		lhm.remove(null);
		System.out.println(lhm);
		
		Map<Integer,String> tm = new TreeMap<Integer, String>();
		//it follow insertion order 
		tm.put(5,"sss");
		tm.put(9,"bbb");
		tm.put(1,"ccc");
		tm.put(3,"aaa");
		tm.put(8,"aaa");
		tm.put(5,"mmm");
	//	tm.put(null,"aaa");
	//	tm.put(null,null); cant add null
		System.out.println(tm);
		System.out.println(tm.containsKey(1));
		System.out.println(tm.containsValue("sss"));          //false because mmm replace sss at 5 key
		System.out.println(tm.isEmpty());
		System.out.println(tm.size());
		tm.remove(9);
		System.out.println(tm);
		
	}

}
