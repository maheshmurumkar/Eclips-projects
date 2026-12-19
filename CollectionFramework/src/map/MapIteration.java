package map;

import java.security.KeyStore.Entry;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MapIteration {

	public static void main(String[] args) {
		Map<Integer, String> hm = new HashMap<Integer, String>();
		hm.put(1,"sss");
		hm.put(2,"bbb");
		hm.put(3,"ccc");
		hm.put(4,"ddd");
		hm.put(6,"aaa");
		hm.put(5,"mmm");
		
		System.out.println("=============================");
		System.out.println("KEY SE METHOD");
		Set<Integer> shm=hm.keySet();
		
		System.out.println("=============================");
		System.out.println("BY ITERATOR");
		System.out.println("=============================");
		Iterator<Integer>itr=shm.iterator();
		while(itr.hasNext()) {
			Integer i=itr.next();
			System.out.println(i+" = "+hm.get(i));
		}
		System.out.println("=============================");
		System.out.println("BY FOR EACH LOOP");
		System.out.println("=============================");
		for(Integer s:shm) {
			System.out.println(s+" = "+hm.get(s));
		}
		System.out.println("=============================");
		System.out.println("BY ENTRY SET METHOD");
		System.out.println("=============================");
		System.out.println("BY ITERATOR");
		System.out.println("=============================");
        Set<Map.Entry<Integer, String>> shm2 = hm.entrySet();
		Iterator<Map.Entry<Integer, String>> itr2=shm2.iterator();
		while(itr2.hasNext()) {
			Map.Entry<Integer, String> ik=itr2.next();
			System.out.println(ik);
		}
		System.out.println("=============================");
		System.out.println("BY FOR EACH LOOP");
		System.out.println("=============================");
		for(Map.Entry<Integer, String> ik:shm2) {
			System.out.println(ik);                                 //adding update cause while iterating cause exception concurent modificatin exception 
		}																		//fail fast
		System.out.println("=============================");
		System.out.println("BY VALUE SET METHOD");
		System.out.println("=============================");
		System.out.println("BY ITERATOR");
		System.out.println("=============================");
		Set<String> shm3  = new HashSet<String>( hm.values());
		Iterator<String>itr3=shm3.iterator();
		while(itr3.hasNext()) {
			String s=itr3.next();
			System.out.println("can only print values no key: "+s);
		}
		System.out.println("=============================");
		System.out.println("BY FOR EACH LOOP");
		System.out.println("=============================");
		for(String s:shm3) {
			System.out.println("can only print values no key: "+s);
		}
	}

}
