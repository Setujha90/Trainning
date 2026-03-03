package Day25_Custom_Compator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class AnimalDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Animal a1 = new Animal(12,"Dog",30);
		Animal a2 = new Animal(16,"cat",3);
		Animal a3 = new Animal(1,"cow",34);
		Animal a4 = new Animal(1,"bull",50);

//		System
        List<Animal> arr = new ArrayList<>();
        arr.add(a1);
        arr.add(a2);
        arr.add(a3);
        arr.add(a4);
        
        
        //First way using legacy java code
//        Collections.sort(arr);
//        System.out.println(arr);
        
        
        //in java 8+ we can use this 
//        arr.sort(null);
//        System.out.println(arr);
//        
        //same as above
        arr.sort(Comparator.naturalOrder());
        System.out.println(arr);
	}

}
