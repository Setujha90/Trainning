package Day26_Lambda;

import java.util.*;
import java.util.function.IntPredicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CustomOperation {

//	public static List<Integer> filterOdd(int[] arr){
//		List<Integer> ans=new ArrayList<>();
//		for(Integer it:arr) {
//			if(it%2==0) {
//				ans.add(it);
//			}
//		}
//		return ans;
//	}
	
	public static List<Integer> filterOdd(int [] arr){
		//By stream
		List<Integer> res = new ArrayList<>();
		
		IntPredicate intPredicate = (int value)->{
			return value%2==0;
		};
		
	   return	Arrays.stream(arr).filter(intPredicate).boxed().toList();
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] arr = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
		System.out.println(filterOdd(arr));

	}

}
