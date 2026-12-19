package set;


import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;


public class UniversitySet {

	public Set<Set<String>> addUniversity(){
		
		Set<String> MUM = new LinkedHashSet<String>();
		MUM.add("B.Tech Aero");
		MUM.add("M.Tech Civil");
		MUM.add("B.Tech Soft");
		
		Set<String> PCMC = new LinkedHashSet<String>();
		PCMC.add("science");
		PCMC.add("comerce");
		PCMC.add("art");
		
		Set<String> PUNE = new LinkedHashSet<String>();
		PUNE.add("medical");
		PUNE.add("Nursing");
		PUNE.add("Pharma");
		
		Set<Set<String>> alluni= new LinkedHashSet<Set<String>>();
		alluni.add(MUM);
		alluni.add(PCMC);
		alluni.add(PUNE);
		
		return alluni;
	}
	public static void main(String[] args) {
		UniversitySet ul = new UniversitySet();
		Set<Set<String>> alluni=ul.addUniversity();
		System.out.println(alluni);
		
		System.out.println("=========================================");
		System.out.println("============== BY ITERATOR  =============");
		System.out.println("=========================================");
		
		Iterator<Set<String>>itr=alluni.iterator();
		while(itr.hasNext()) {
			Set<String> ls= itr.next();
			System.out.println(ls);
			
			Iterator<String> s=ls.iterator();
			while(s.hasNext()) {
				System.out.println(s.next());
			}
		}
		System.out.println("=========================================");
		System.out.println("============BY FOR EACH LOOP=============");
		System.out.println("=========================================");	
				
		for(Set<String> fls:alluni) {
			System.out.println(fls);
			for(String fs:fls) {
				System.out.println(fs);
			}
			
		}
	
	}

}
