package set;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;


public class TreeSetexam {
	
	public Set<Set<String>> addState() {
		
		Set<String> mh = new TreeSet<String>();
		mh.add("nagar");
		mh.add("nashik");
		mh.add("pune");
		
		Set<String> gj = new TreeSet<String>();
		gj.add("gandhinagar");
		gj.add("surat");
		gj.add("saputara");
		
		Set<String> up = new TreeSet<String>();
		up.add("ayodhya");
		up.add("prayagraj");
		up.add("kashi");
		
		Set<Set<String>> Ind= new LinkedHashSet<Set<String>>();
		
		Ind.add(mh);
		Ind.add(gj);
		Ind.add(up);
		return Ind;
	}
	
	public static void main(String[] args) {

		TreeSetexam merg = new TreeSetexam();
		Set<Set<String>> list=merg.addState();
		System.out.println(list);
		
		System.out.println("=========================================");
		System.out.println("============== BY ITERATOR  =============");
		System.out.println("=========================================");
		
		
		Iterator<Set<String>> itr=list.iterator();		
		while(itr.hasNext()) {
			Set<String> sub1 = itr.next();
			System.out.println(sub1);
			
			 Iterator<String> sub2=sub1.iterator();
			 while(sub2.hasNext()) {
				 System.out.println(sub2.next());
			 }
		}
		
		System.out.println("=========================================");
		System.out.println("============BY FOR EACH LOOP=============");
		System.out.println("=========================================");	
				
		
		for(Set<String> ls:list) {
			System.out.println(ls);
			for(String a: ls) {
				System.out.println(a);
			}
		}
	}

}
