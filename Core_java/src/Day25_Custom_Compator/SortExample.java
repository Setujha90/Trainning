package Day25_Custom_Compator;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;
import java.util.*;

public class SortExample implements Comparable<SortExample> {
	int id;
    String name;
    String email;
    LocalDate dateofBirth;
    LocalTime timeofBirth;
    
    
    
	public SortExample(int id, String name, String email, LocalDate dateofBirth, LocalTime timeofBirth) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.dateofBirth = dateofBirth;
		this.timeofBirth = timeofBirth;
	
	}
	
	 @Override
	    public int compareTo(SortExample o) {
		 
//	        return this.id-o.id; // ascending
		 int dateCompare = this.dateofBirth.compareTo(o.dateofBirth);

		    if (dateCompare != 0) {
		        return dateCompare; // if dates are different, return result
		    }

		    // 2️⃣ If dates are same, compare time of birth
		    return this.timeofBirth.compareTo(o.timeofBirth);
	    }

	    @Override
	    public String toString() {
	        return "id: " + id + " name: " + name;
	    }

   
	
	public static List<SortExample> getSortedEmployee(SortExample [] employee){
		
		Arrays.sort(employee);
		
		List<SortExample> res=new ArrayList<>(Arrays.asList(employee));
		
		return res;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SortExample [] employee = { new SortExample(10,"name1","name1@gmail",LocalDate.of(2000,Month.DECEMBER, 01),LocalTime.of(10, 25)),
				new SortExample(2, "name2", "name2@gmail.com",
				        LocalDate.of(1999, Month.JANUARY, 15),
				        LocalTime.of(9, 30)),

				new SortExample(3, "name3", "name3@gmail.com",
				        LocalDate.of(2001, Month.MARCH, 22),
				        LocalTime.of(11, 45)),

				new SortExample(4, "name4", "name4@gmail.com",
				        LocalDate.of(2000,Month.DECEMBER, 01),
				        LocalTime.of(4, 10)),

				new SortExample(5, "name5", "name5@gmail.com",
				        LocalDate.of(2002, Month.NOVEMBER, 18),
				        LocalTime.of(16, 55))

		};
		
		List<SortExample> sortedEmployee=getSortedEmployee(employee);
		
		for(SortExample e:sortedEmployee) {
			System.out.println(e);
		}
		

	}
	

}
