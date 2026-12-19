package CollectionClass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CollectionsMethod {

	public static void main(String[] args) {
		CopyOnWriteArrayList<Integer> safelist= new CopyOnWriteArrayList<Integer>();
		//1 addall
		Collections.addAll(safelist, 10,20,80,60,40,900,5);
		System.out.println(safelist);
		
List<String> al = new ArrayList();
		al.add("mahesh");
		al.add("om");
		al.add("sham");
		al.add("ram");
		al.add("mahi");
		al.add("dada");
		al.add("sham");
		System.out.println(al);
		List<String> al1=	Collections.emptyList();
        Collections.sort(al);
    	System.out.println(al);
    	Collections.shuffle(al);
    	System.out.println(al);
    	al=Collections.unmodifiableList(al);
    	al.add("aaaa");
    //	System.out.println(al);
    	System.out.println(Collections.min(al));
    	System.out.println(Collections.max(al));
    	
	}

}
