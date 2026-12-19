package failsafefailfast;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

public class FailSafeexa {

	public static void main(String[] args) {
		//fail safe , ArrayList=CopyOnWriteArrayList
		//			ArraySet=CopyOnWriteArraySet
		//			HashSet=concurrentHashMap.newkeySet();
		// 			TreeSet=ConcurrentSkipListSet
		//			HashMap=concurrentHashMap
		//          TreeMap=ConcurrentSkipListMap
		// nothing for linkedHashSet and LinkedHashMap
		CopyOnWriteArrayList<Integer> safelist= new CopyOnWriteArrayList<Integer>();
		Collections.addAll(safelist, 10,20,80,60,40,900,5);
		System.out.println(safelist);
		
		Iterator<Integer>itr=safelist.iterator();
		while(itr.hasNext()) {
			safelist.add(500);
		       itr.next();//                         if you dont write it the 500 will be added on 0 index for infinite time it change 0 to 1 and so on upto 7 here
			//System.out.println(safelist);
		}
		System.out.println("======================================================================================================");
		for(Integer i:safelist) {
			safelist.add(500);
			//System.out.println(safelist);
		}
		
		CopyOnWriteArraySet<Integer> safeset = new CopyOnWriteArraySet<Integer>();
		Collections.addAll(safeset, 10,20,80,60,40,900,5 );
	
		Iterator<Integer>itr2=safeset.iterator();
		while(itr2.hasNext()) {
			safeset.add(500);  //this 500 will always add same value on last index of set and will be replace by same next value as set don"t add duplicate
		       itr2.next();//                         if you dont write it the 500 will be added on 0 index for infinite time it change 0 to 1 and so on upto 7 here
			System.out.println(safeset);
		}
		
		for(Integer i:safeset) {
			safeset.add(400);
			//i. will always add same value on last indes of set as it dont show cause set dont accept duplicate values
			//System.out.println(safeset);
		}
		//file safe equivalent of TreeSet i.e. sorted
		ConcurrentSkipListSet<Integer> safetreeset= new ConcurrentSkipListSet<Integer>();//treeset
		Collections.addAll(safetreeset, 10,20,80,60,40,900,5 );
		for(Integer i:safetreeset) {
			safetreeset.add(900);
			//System.out.println(safetreeset);
		}
		
		ConcurrentHashMap<Integer, Integer> shashmap= new ConcurrentHashMap<>();
	    //shashmap.putAll(Map.of(1,10,2,20,3,80,4,60,5,40,6,900,7,5,9,90));    introduced in java 9 not work in java 8
		shashmap.put(1,80);
		shashmap.put(2,987);
		shashmap.put(3,806);
		shashmap.put(18,870);
		System.out.println(shashmap);
		Set<Map.Entry<Integer,Integer>>setmap=shashmap.entrySet();
		for(Map.Entry<Integer, Integer> map:setmap) {
			shashmap.put(15,870);
			System.out.println(setmap);
		}
		
		//slow write - heigh memory=one thing to remember when you call "copyon" it will usesnapshot of collection i.e. when add method call java "clone" entire array in background and add new item
		//fast write -low memory=in case of "concurrent" the iterator works on live data the loop may or may not see element you add (cause elements added randomly) 
	}

}
