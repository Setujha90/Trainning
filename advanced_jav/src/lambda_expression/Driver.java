package lambda_expression;


@FunctionalInterface
interface Demo {
	void sample(int num);
	
	static void test() {
	   System.out.println("Hello");
	}
}

public class Driver{
	public static void main(String[] args) {
		Demo demo = (num)->{
			System.out.println("Abstract method");
			System.out.println("Number: "+num);
		};
		
		demo.sample(100);
	}
}
