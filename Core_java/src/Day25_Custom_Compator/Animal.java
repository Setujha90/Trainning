package Day25_Custom_Compator;

public class Animal implements Comparable<Animal> {
	
	int age;
	String name;
	int weight;
	
	
	public Animal(int age, String name, int weight) {
		super();
		this.age = age;
		this.name = name;
		this.weight = weight;
	}


	@Override
	public String toString() {
		return "Animal [age=" + age + ", name=" + name + ", weight=" + weight + "]";
	}
	
	public int compareTo(Animal a) {
		if(this.age==a.age) {
			return this.name.compareTo(a.name);
		}
		return this.age-a.age;
	}

	

}
