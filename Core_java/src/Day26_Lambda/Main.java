package Day26_Lambda;

interface Parent{
	void function(Number number);
}

public class Main {
	
	public static void main(String[] args) {
		Parent parent = new Parent() {
			public void function(Number number) {
				System.out.println("Number "+number);
			}
		}; // this is the way of anonmous implementation
	
	parent.function(13);
	
	Parent parent1 = number->System.out.println("Number :"+number); //way to represent in lamba expression
	
	parent1.function(23);
	}

}
