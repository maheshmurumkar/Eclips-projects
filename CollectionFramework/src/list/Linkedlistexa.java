package list;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Linkedlistexa {

	public static void main(String[] args) {
		List<Integer> li =new LinkedList<Integer>(); //same as the list but when we perform any action on list it will assign new memory
		li.add(1);									//linkedlist is joined with nodes so it dont add new memory perform action on existing list 
		                                             
		li.add(2);
		li.add(3);
		li.add(null);
		li.add(8);
		li.add(3);
		li.add(5);
		li.add(null);
		
		System.out.println(li.size());
		System.out.println(li);

System.out.println(li.get(0));
//int i= li.remove(7); 
 int i= li.remove(6);
 System.out.println(i);

Iterator<Integer> itr=li.iterator();
while(itr.hasNext()) {
	System.out.print(itr.next()+" ");
}
System.out.println();
	for(Integer a:li) {
	
		System.out.print(a);
	}


	}

}
