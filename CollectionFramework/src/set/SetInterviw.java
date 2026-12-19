package set;

import java.util.HashSet;
import java.util.Set;

public class SetInterviw {
	public static void main(String[] args) {
		String a= "abc";
		String b = new String("abc");
		String c = "ab";
		String d= c.concat("c");
		String e =c+"c";
		String f = new String("abc");
		
		
		
	Set<String> st = new HashSet<String>();
		st.add(a);
		st.add(b);
		st.add(c);
		st.add(d);
		st.add(e);
		st.add(b);
		st.add(f);
		st.add(b);
		
		System.out.println(st.size());
	
	}

}
