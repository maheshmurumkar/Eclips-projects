package list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WaysconArrayList {

	public static void main(String[] args) {
		
		//using default constructor
		List <String> ls = new ArrayList<String>();
		ls.add("aaa");
		ls.add("bbb");
		ls.add("ccc");
		System.out.println(ls);
		
		
		//using initial capacity
		ArrayList <Integer> ls2 = new ArrayList<Integer>();
		ls2.ensureCapacity(50);                //increase capacity of list       //cant call to List only aplicable to ArrayList
		
		ArrayList <Integer> ls5 = new ArrayList<Integer>(50);
		ls5.add(1);
		ls5.add(2);
		ls5.add(1);
		ls5.add(2);
		ls5.add(1);
		ls5.add(2);
		ls5.add(1);
		ls5.add(2);
		ls5.trimToSize();    //it does not remove elements  it frees extra memory and fix array of give size when called //cant call to List only for ArrrayList
		ls5.add(4);
		
		//using another collection
		List <String> ls3 = new ArrayList<String>(ls);
		System.out.println(ls3);
		
		//using arrays.asList
		List <String> ls4 = new ArrayList<String>(Arrays.asList("DDD", "EEE", "FFF"));
System.out.println(ls4);
	}

}
