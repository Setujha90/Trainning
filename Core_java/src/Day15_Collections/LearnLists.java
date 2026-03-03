package Day15_Collections;
import java.util.*;

public class LearnLists {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list = new ArrayList<>();
		
		
		list.add(23);
		list.add(45);
		list.add(1);
		
//		list.remove(1); // remove element present at 1 index
//		list.remove(Integer.valueOf(1)); //first converted int to Integer object , then we are finding that number and deleting it;
		
		System.out.println(list);
		
		Object [] a = list.toArray();
		for(Object i:a) {
			Integer it = (Integer)i;
			System.out.println(i);
		}
		
		Stack<Integer> st  = new Stack<>();
		
		ArrayDeque<Integer> stack = new ArrayDeque<>();
		

	}

}
