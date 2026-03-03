package DAy22_Hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.*;

public class DSAQuestions {

	public static char repeatingCharacterIndex(String content) {

		Map<Character, Integer> map = new HashMap<>();

		for (int i = 0; i < content.length(); i++) {
			
			char ch = content.charAt(i);
			
			if (map.containsKey(ch)) {
//				return map.get(ch);
				return ch;
			} else {
				map.put(ch, i);
			}
		}
		return ' ';
	}
	
	public static void freq(int [] arr){
		Map<Integer,Integer> mp = new HashMap<>();
		for(int i =0;i<arr.length;i++) {
			mp.put(arr[i], mp.getOrDefault(arr[i], 0)+1);
		}
		for(Map.Entry<Integer, Integer> it : mp.entrySet()) {
			System.out.println(it.getKey()+"->"+it.getValue());
		}
	}
	
	public static List<List<String>> groupAnagram(String [] words){
		  List<List<String>> result = new ArrayList<>();
		    Map<String, List<String>> map = new HashMap<>();

		    for (int i = 0; i < words.length; i++) {
		        String s = words[i];

		        char[] arr = s.toCharArray();
		        Arrays.sort(arr);
		        String key = new String(arr); 

		        if (!map.containsKey(key)) {
		            map.put(key, new ArrayList<>());
		        }
		        map.get(key).add(s);
		    }

		    for (List<String> group : map.values()) {
		        result.add(group);
		    }

		    return result;
	}
	
	public static void printuniquechar(String s) {
		char[] a = s.toCharArray(); 
		Arrays.sort(a);
		Map<Character,Integer> mp = new HashMap<>();
		
		 for (char c : a) {
		        mp.put(c, mp.getOrDefault(c, 0) + 1);
		    }
		  
		for(Map.Entry<Character, Integer> it : mp.entrySet()) {
			if(it.getValue()==1) {
				System.out.println(it.getKey());
			}
		}

	}
	
	public static int longestConsecutive(int [] arr) {

	    if (arr.length == 0) return 0;

	    Arrays.sort(arr);

	    int count = 1;
	    int maxi = 1;

	    for (int i = 1; i < arr.length; i++) {

	        if (arr[i] == arr[i - 1]) {
	            continue;
	        }

	        if (arr[i] == arr[i - 1] + 1) {
	            count++;
	        } else {
	            count = 1;
	        }

	        maxi = Math.max(maxi, count);
	    }

	    return maxi;
	}

	public static void main(String[] args) {

		String content = "abdjcklabjckl";
		int [] arr = {1,2,3,2,5,6,8,7,1};
//		Arrays.sort(arr);
		
		freq(arr);
		
		System.out.println("Repeating character first  : " + repeatingCharacterIndex(content));
		
		String [] words = {"cat","tea","tan","ate","tab","eat","bat"};
		List<List<String>> lists = groupAnagram(words);
		System.out.println(lists);
		
		printuniquechar("aaabsfgds");
		
		int [] arr1 = {100,4,200,1,3,2};
		int x= longestConsecutive(arr1);
		System.out.println(x);
	}

}