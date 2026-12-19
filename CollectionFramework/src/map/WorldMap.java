package map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class WorldMap {

	public Map<String, Map<String, List<String>>> addCountry() {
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

		Map<String, List<String>> India = new HashMap<String, List<String>>();
		India.put("MAHARASHTRA", Maharashtra);
		India.put("GUJRAT", Gujrat);
		India.put("UTTARPRADESH", UttarPradesh);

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

		Map<String, List<String>> Norway = new HashMap<String, List<String>>();
		Norway.put("Vestland", Vestland);
		Norway.put("Trondelag", Trondelag);
		Norway.put("Rogaland", Rogaland);

		Map<String, Map<String, List<String>>> World = new HashMap<String, Map<String, List<String>>>();
		World.put("India", India);
		World.put("Norway", Norway);

		return World;
	}

	public static void main(String[] args) {
		WorldMap wm = new WorldMap();
		Map<String, Map<String, List<String>>> World = wm.addCountry();
		System.out.println(World);

		System.out.println("=========================================");
		System.out.println("========== BY KEYSET ITERATOR  ==========");
		System.out.println("=========================================");
		Set<String> setworld = World.keySet();
		Iterator<String> itr1 = setworld.iterator();
		while (itr1.hasNext()) {
			String s1 = itr1.next();
			System.out.println("country" + s1);

			Map<String, List<String>> statesmap = World.get(s1);
			System.out.println("State List : " + statesmap);

			Set<String> setstates = statesmap.keySet();
			Iterator<String> itr2 = setstates.iterator();

			while (itr2.hasNext()) {
				String s2 = itr2.next();
				System.out.println(s2);

				List<String> citylist = statesmap.get(s2);
				System.out.println(citylist);

				Iterator<String> itr3 = citylist.iterator();
				while (itr3.hasNext()) {
					String s3 = itr3.next();
					System.out.println(s3);
					// System.out.println(s1+" "+s2+" "+s3);
				}
			}
		}
		System.out.println("=============================");
		System.out.println("BY FOR EACH LOOP");
		System.out.println("=============================");
		for (String country : setworld) {
			System.out.println(country);

			Map<String, List<String>> Mapstates = World.get(country);
			System.out.println(Mapstates);

			Set<String> setstates = Mapstates.keySet();
			for (String state : setstates) {
				System.out.println(state);

				List<String> listcity = Mapstates.get(state);
				System.out.println(listcity);

				for (String city : listcity) {
					System.out.println(city);
				}
			}
		}

		System.out.println("=========================================");
		System.out.println("========= BY ENTRYSET ITERATOR  =========");
		System.out.println("=========================================");
		Set<Map.Entry<String, Map<String, List<String>>>> Setw = World.entrySet();

		Iterator<Map.Entry<String, Map<String, List<String>>>> itr11 = Setw.iterator();
		while (itr11.hasNext()) {
			Map.Entry<String, Map<String, List<String>>> country = itr11.next();
			System.out.println(country.getKey());

			Map<String, List<String>> statesmap = country.getValue();
			Set<Map.Entry<String, List<String>>> setstate = statesmap.entrySet();
			Iterator<Map.Entry<String, List<String>>> itr22 = setstate.iterator();
			while (itr22.hasNext()) {
				Map.Entry<String, List<String>> state = itr22.next();
				System.out.println(state);

				List<String> liststate = state.getValue();
				Iterator<String> itr33 = liststate.iterator();
				while (itr33.hasNext()) {
					System.out.println(itr33.next());
				}
			}
		}
		System.out.println("=============================");
		System.out.println("===== BY FOR EACH LOOP=======");
		System.out.println("=============================");

		for (Map.Entry<String, Map<String, List<String>>> f1 : Setw) {
			System.out.println(f1);
			System.out.println(f1.getKey());

			Map<String, List<String>> statesmap = f1.getValue();
			Set<Map.Entry<String, List<String>>> setstate = statesmap.entrySet();
			for (Map.Entry<String, List<String>> f2 : setstate) {
				System.out.println(f2);
				System.out.println(f2.getKey());

				List<String> city = f2.getValue();
				for (String cityname : city) {
					System.out.println(cityname);
				}
			}
		}

	}

}
