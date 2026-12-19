package set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class WorldSet {
	
	public Set<Set<Set<String>>> addCountryState() {
		
		Set<String> Maharashtra = new HashSet<String>();
		Maharashtra.add("Nagar");
		Maharashtra.add("Nashik");
		Maharashtra.add("Pune");
		
		Set<String> Gujrat = new HashSet<String>();
		Gujrat.add("Gandhinagar");
		Gujrat.add("Surat");
		Gujrat.add("Saputara");
		
		Set<String> UttarPradesh = new HashSet<String>();
		UttarPradesh.add("Ayodhya");
		UttarPradesh.add("Prayagraj");
		UttarPradesh.add("Kashi");
			
		Set<Set<String>> India= new HashSet<Set<String>>();
		India.add(Maharashtra);
		India.add(Gujrat);
		India.add(UttarPradesh);
		
		Set<String> Vestland = new HashSet<String>();
		Vestland.add("Bergen");
		Vestland.add("Flam");
		Vestland.add("Voss");
		
		Set<String> Trondelag = new HashSet<String>();
		Trondelag.add("Trondheim");
		Trondelag.add("Steinkjer");
		Trondelag.add("Roros");
		
		Set<String> Rogaland = new HashSet<String>();
		Rogaland.add("Stavnagar");
		Rogaland.add("Sandnes");
		Rogaland.add("Haugesund");
			
		Set<Set<String>> Norway= new HashSet<Set<String>>();
		Norway.add(Vestland);
		Norway.add(Trondelag);
		Norway.add(Rogaland);
		
		Set<Set<Set<String>>> World = new HashSet<Set<Set<String>>>();
		World.add(India);
		World.add(Norway);
		
		return World;	
	}
public static void main(String[] args) {
	WorldSet ws = new WorldSet();
	Set<Set<Set<String>>> sssst=ws.addCountryState();
	
	System.out.println(ws);
	System.out.println("=========================================");
	System.out.println("============== BY ITERATOR  =============");
	System.out.println("=========================================");
	
	Iterator<Set<Set<String>>> itr1=sssst.iterator();
	while(itr1.hasNext()) {
		Set<Set<String>> ssst =itr1.next();
		System.out.println(ssst);
		
		Iterator<Set<String>> itr2=ssst.iterator();
		while(itr2.hasNext()) {
			Set<String> sst=itr2.next();
			System.out.println(sst);
			
		Iterator<String> itr3=sst.iterator();
		while(itr3.hasNext()) {
			String st = itr3.next();
			System.out.println(st);
		}
		}								
	}
	
	System.out.println("=========================================");
	System.out.println("============BY FOR EACH LOOP=============");
	System.out.println("=========================================");
	
	for(Set<Set<String>>ssst :sssst) {
		System.out.println(ssst);
		for(Set<String> sst: ssst) {
			System.out.println(sst);
			for(String st:sst ) {
				System.out.println(st);
			}
		}
		
	}
}
}
