package functional_interface;

import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//*Predicate<T> *//
		
		// use to check wheather the condition is true or false;
		
		Predicate<Integer> iseven =  number-> number%2==0;   // implement the iseven check the condition and return boolean
		
		System.out.println(iseven.test(23));
		
		
		//* Function<T,R> *//
		
		// use to perform the operations on data
		
		Function<Integer,Integer>  multi = number -> number*number;
		
		System.out.println(multi.apply(4));
		
		//* Supplier *//
		
		// use to generate the result
		
		  Supplier<Integer> generateRandom = () -> new Random().nextInt(1000);
		  
		  Integer res  = generateRandom.get();
		  System.out.println(res);
		  
		//* Consumer *//
		  
		  Consumer<Integer> consumeVal = number -> System.out.println(number);
		  
		  consumeVal.accept(23);
	}

}
