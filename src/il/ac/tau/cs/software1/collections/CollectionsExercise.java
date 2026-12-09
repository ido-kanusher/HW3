package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> count = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character key = entry.getKey();
				Set<String> valueSet = entry.getValue();
				if (!count.containsKey(key)) {
					count.put(key, new HashMap<>());
				}
				Map<String, Integer> innerMap = count.get(key);
				for (String value : valueSet) {
					innerMap.put(value, innerMap.getOrDefault(value, 0) + 1);
				}
			}
		}

		Map<Character, Integer> result = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : count.entrySet()) {
			int maxCount = 0;
			for (int valueCount : entry.getValue().values()) {
				if (valueCount > maxCount) {
					maxCount = valueCount;
				}
			}
			result.put(entry.getKey(), maxCount);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */

	private static class WeirdComparator implements Comparator<Integer> {
		private final int p;

		public WeirdComparator(int p) {
			this.p = p;
		}

		@Override
		public int compare(Integer a, Integer b) {
			return Double.compare(Math.cos(a % p), Math.cos(b % p));
		}
	}

	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sortedList = new ArrayList<>(lst);
		Collections.sort(sortedList, new WeirdComparator(p));
		return sortedList;
	}
}
