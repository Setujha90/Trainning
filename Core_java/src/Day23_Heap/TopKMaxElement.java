package Day23_Heap;

import java.util.Arrays;
import java.util.PriorityQueue;

public class TopKMaxElement {
	
	public static int[] topkmaxele(int [] arr,int k) {
		int [] result = new int[k];
		
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		
		
		for(int i =0;i<arr.length;i++) {
			pq.add(arr[i]);
		}
		while(pq.size()>k) {
			pq.poll();
		}
		for(int i=0;i<k;i++) {
			result[k-i-1]=pq.poll();
		}
		
		return result;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr = {2,1,3,5,4,7,9,1009};
		int k = 3;
		int [] res=topkmaxele(arr,k);
		System.out.println(Arrays.toString(res));

	}

}
