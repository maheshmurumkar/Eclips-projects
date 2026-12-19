package set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;


public class SetType {

	public static void main(String[] args) {
		
		Set<Integer> si = new HashSet<Integer>();
		//no duplicate
		//null at first point in every datatype case buut as we no know the data dont follow
		//index order and get shuffled at time of printing so it dont show null at first point 
		//only show in case of integer raper class
		//no index maintain
		
		//it places into internal array based on there hash code and 
		
		si.add(1);
		si.add(2);
		si.add(4);
		si.add(9);
		si.add(2);
		si.add(6);
		si.add(1);
		si.add(0);
		si.add(null);
		si.add(null);
		System.out.println(si.size());
		System.out.println(si);
		// output= [0, null, 1, 2, 4, 6, 9] //it places into internal array based on there hash code and 
		//because default hashset start with 16 buckets (indices 0 to 15)
		//since for small positive integer have there hash codes same as that of their number 0 goes into zero bucket 1 into 1st bucket so on
		//when you add greter than 16 it will again assign by cheaking empty bucket
		// as we discussed above null goes at first position that is 0 index it goes right behind 0 integer but while printing it show after zero
		
		Set<Integer> lsi = new LinkedHashSet<Integer>();
		//follow insertion order no get method because it are not designed as on indices but linked by nodes
		//internally lhs uses hash table with doubly linked list to track insertion order
		lsi.add(1);
		lsi.add(2);
		lsi.add(4);
		lsi.add(9);
		lsi.add(2);
		lsi.add(6);
		lsi.add(1);
		lsi.add(0);
		lsi.add(null);
		lsi.add(null);
		System.out.println(lsi.size());
		System.out.println(lsi);
		
		Set<Integer> tsi = new TreeSet<Integer>();
		//sort data by ascending order
		tsi.add(1);
		//tsi.add(null);
		tsi.add(2);
		tsi.add(4);
		tsi.add(9);
		tsi.add(2);
		tsi.add(6);
		tsi.add(1);
		tsi.add(0);
		//tsi.add(null);   //cant add null into tree set
		System.out.println(tsi.size());
		System.out.println(tsi);
	}

}
