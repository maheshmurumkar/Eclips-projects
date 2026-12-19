package list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GenericListIteration {

	public static void main(String[] args) {

		List<String> ls= new ArrayList<String>();
ls.add("aa");
ls.add("bb");
ls.add("cc");
ls.add("dd");
ls.add("ee");
ls.add("ff");
ls.add("gg");
ls.add("hh");
ls.add("ii");
ls.add("jj");

System.out.println(ls);
System.out.println(ls.get(4));
ls.remove(1);		
System.out.println(ls);

	Iterator<String> itr=ls.iterator();
		while(itr.hasNext()) {
		String s = itr.next();
		System.out.print(s+" ");
		}
		
		for(String st:ls) {
			System.out.println(st);
		}
		
	}

}
