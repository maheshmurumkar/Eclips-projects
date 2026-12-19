package list;

import java.util.ArrayList;
import java.util.List;

public class ListExample {

	public static void main(String[] args) {

		List al = new ArrayList();
		
		al.add(10);
		al.add(10);
		al.add(10);
		al.add(10);
		al.add("mahi");
		al.add('a');

		System.out.println(al);
		System.out.println(al.get(4));
		al.remove(5);
		System.out.println(al.size());
		System.out.println(al.isEmpty());
		System.out.println(al.contains(10));
		
	}

}
