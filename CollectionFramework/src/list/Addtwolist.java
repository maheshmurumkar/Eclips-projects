package list;

import java.util.ArrayList;
import java.util.List;

public class Addtwolist {

	public static void main(String[] args) {
		List<String> al = new ArrayList();
		
		al.add("mahesh");
		al.add("om");
		al.add("sham");
		al.add("ram");
		al.add("mahi");
		al.add("dada");
		al.add("sham");
		
List<String> all = new ArrayList();
		
		all.add("mahesh");
		all.add("om");
		all.add("sham");
		all.add("ram");
		all.add("mahi");
		all.add("dada");
		all.add("sham");
		
		System.out.println(al);
		al.add(3, "nana");    //used to add elemt at end and also at particular index it doesent replace but extend the list length
		System.out.println(al.get(3));
		System.out.println(al);
		al.set(1, "mama");     //only used to replace index at particular index and dont change the arraylist length
		System.out.println(al.get(1));
		System.out.println(al);
		
		al.addAll(all);     //add two string at last
		System.out.println(al);
		al.addAll(3, all);   // add another string at particular position
		System.out.println(al);
		
		al.remove(1);
		System.out.println(al);
		
		String given = "mahi";
		al.remove("mahi");                  //only remove the first found object
		System.out.println(al);
		al.removeIf(s->s.startsWith("s"));      //remove all
		System.out.println(al);
		al.removeIf(s->s.equals("mahesh"));
		System.out.println(al);
		//al.removeIf(s->s.length()<6);
		//System.out.println(al);
	//al.clear();
	//System.out.println(al);
		al.add("aa");
		al.add("bb");
	al.removeAll(all);             //it will remove all element of all as well as of al which are similar to it
	System.out.println(al);
	}

}