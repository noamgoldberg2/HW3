package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList; 
import java.util.Collections;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> result = new HashMap<>(); 
		Map<Character, Map<String,Integer>> helper = new HashMap<>(); 

		for (Map<Character, Set<String>> map : mapsList) {
			for (Character c : map.keySet()){
				if (helper.containsKey(c) == false){
					helper.put(c,new HashMap<>()); 
				}
				Map<String, Integer> counter = helper.get(c);
				for (String s : map.get(c)){
					if (counter.containsKey(s) == false){
						counter.put(s,0);
					}
					int count = counter.get(s) ; 
					counter.put(s,count +1 );
				}
			}
		}
		for (Character c : helper.keySet()) {
			int max = 0;
			Map<String, Integer> counter = helper.get(c);
			for (int i : counter.values()){
				if (i>max){
					max = i ;
				}
			}
			result.put(c,max); 

		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> res = new ArrayList<>(lst) ;
		Collections.sort(res, new Comparator<Integer>() {
    		@Override
    		public int compare(Integer a, Integer b) {
				double res1 = Math.cos(a%p);
				double res2 = Math.cos(b%p);
				return Double.compare(res1, res2); 
			}
		});	
	return res;	
	}
}
