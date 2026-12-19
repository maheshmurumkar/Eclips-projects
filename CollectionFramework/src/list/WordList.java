package list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class WordList {

	public List<List<List<String>>> addCountry() {
		List<String> Maharashtra = new ArrayList<String>();
		Maharashtra.add("Nagar");
		Maharashtra.add("Nashik");
		Maharashtra.add("Pune");
		
		List<String> Gujrat = new ArrayList<String>();
		Gujrat.add("Gandhinagar");
		Gujrat.add("Surat");
		Gujrat.add("Saputara");
		
		List<String> UttarPradesh = new ArrayList<String>();
		UttarPradesh.add("Ayodhya");
		UttarPradesh.add("Prayagraj");
		UttarPradesh.add("Kashi");
			
		List<List<String>> India= new ArrayList<List<String>>();
		India.add(Maharashtra);
		India.add(Gujrat);
		India.add(UttarPradesh);
		
		List<String> Vestland = new ArrayList<String>();
		Vestland.add("Bergen");
		Vestland.add("Flam");
		Vestland.add("Voss");
		
		List<String> Trondelag = new ArrayList<String>();
		Trondelag.add("Trondheim");
		Trondelag.add("Steinkjer");
		Trondelag.add("Roros");
		
		List<String> Rogaland = new ArrayList<String>();
		Rogaland.add("Stavnagar");
		Rogaland.add("Sandnes");
		Rogaland.add("Haugesund");
			
		List<List<String>> Norway= new ArrayList<List<String>>();
		Norway.add(Vestland);
		Norway.add(Trondelag);
		Norway.add(Rogaland);
		
		List<List<List<String>>> World = new ArrayList<List<List<String>>>();
		World.add(India);
		World.add(Norway);
		
		return World;
	}
	
	public static void main(String[] args) {
		WordList wl = new WordList();
		List<List<List<String>>> World=wl.addCountry();
		System.out.println(World);
		
		System.out.println("=========================================");
		System.out.println("============== BY ITERATOR  =============");
		System.out.println("=========================================");
		Iterator<List<List<String>>> itr=World.iterator();
		while(itr.hasNext()) {
			List<List<String>> lls=itr.next();
			System.out.println(lls);
			
			Iterator<List<String>>ls=lls.iterator();
			while(ls.hasNext()) {
				List<String> ls2	=ls.next();
			System.out.println(ls2);
			
			Iterator<String> s=ls2.iterator();
			while(s.hasNext()) {
				System.out.println(s.next());
				}
			}		
		}
		System.out.println("=========================================");
		System.out.println("============BY FOR EACH LOOP=============");
		System.out.println("=========================================");
		for(List<List<String>> flls:World) {
			System.out.println(flls);
			for(List<String>fls:flls) {
				System.out.println(fls);
				for(String fs : fls) {
					System.out.println(fs);
				}
			}
		}

		
		
	}

}
