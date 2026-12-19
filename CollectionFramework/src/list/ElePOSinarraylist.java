package list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ElePOSinarraylist {

	public static void main(String[] args) {
		String given="dada";
		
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
				al.add("kaka");
				al.add("dada");
				
				System.out.println(al.get(0));
				System.out.println(al.get(11));
				al.set(11, "tatya");
				System.out.println(al.get(11));
			System.out.println(al.indexOf("dada"));
			System.out.println(al.lastIndexOf("dada"));
			 
		String[] arrayst = al.toArray(new String[0]);     //create new array from arraylist always use new string[0] as al.toarray return object[]
System.out.println(Arrays.toString(arrayst)); 				//which cause classcast exception thats why we need to use new string 
	}

}
