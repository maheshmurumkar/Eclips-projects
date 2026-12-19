package list;

import java.util.ArrayList;
import java.util.List;

public class CheakeleinString {

	public static void main(String[] args) {
		
		String given="dada";
		int count=0;
		List<String> al = new ArrayList();
		al.add("mahesh");
		al.add("om");
		al.add("sham");
		al.add("ram");
		al.add("mahi");
		al.add("dada");
		al.add("sham");
		al.add("ram");
		al.add("mahi");
		al.add("dada");
		al.add("dada");
			System.out.println(al);
	System.out.println(al.get(5));
	System.out.println(al.contains("ram"));
	
		
		for(String s :al) {
			if(given.equals(s)) {
				count++;
			
			}
			
		}
		if(count>0) {
			System.out.println(given+" :This string is present in arraylist "+count+" time");
		}else {
			System.out.println("not present");
		}
List<String> newal=al.subList(0,4);
System.out.println(newal);
	}

}
