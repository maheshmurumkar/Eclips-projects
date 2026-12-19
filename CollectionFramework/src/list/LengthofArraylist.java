package list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class LengthofArraylist {

	public static void main(String[] args) {
		
		String given="dada";
		
List<String> al = new ArrayList();
		int itrcount=0;
		int flcount=0;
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
		
		Iterator<String>sa=al.iterator();
		while(sa.hasNext()) {
			sa.next();
			itrcount++;
		}
System.out.println("arraylist length is: "+itrcount);
		for(String s :al) {
			flcount++;
		}
System.out.println("arraylist length is: "+flcount);

System.out.println(al.size());      //element present in arraylist
System.out.println(al.isEmpty());   //if arraylist is empty or not

	}
	
	

}
