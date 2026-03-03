package Day25_Custom_Compator;
import java.util.*;
import java.time.*;


public class Employee  {
	

	
	public static List<List<String>> getSortedList(List<List<String>> data){
		
		data.sort((a,b)->{
			int date = a.get(4).compareTo(b.get(4));
			if(date !=0) return date;
			int time=a.get(4).compareTo(b.get(4));
			return time;
		});
		return data;
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<List<String>> data = new ArrayList<>();
		 
		data.add(List.of("201", "Zayan", "zayan@gmail.com", "4", "1997-11-23", "09:40", "9876543210"));
		data.add(List.of("202", "Meera", "meera@gmail.com", "2", "2001-06-14", "07:20", "9123456789"));
		data.add(List.of("203", "Arjun", "arjun@gmail.com", "6", "1995-03-02", "10:05", "9988776655"));
		data.add(List.of("204", "Kavya", "kavya@gmail.com", "3", "1997-11-23", "06:50", "8899001122"));
		data.add(List.of("205", "Ishaan", "ishaan@gmail.com", "5", "1999-09-18", "08:30", "9001122334"));
		data.add(List.of("206", "Ritika", "ritika@gmail.com", "1", "2001-06-14", "09:10", "9011223344"));
		
		
//		List<List<String>> res = getSortedList(data); 
//		System.out.println(res.toString());
		
		//use customcompare and parse the date and time to the localdate and localtime and sort
		
//		Collections.sort(data,new MycustomComparator());;
//		System.out.println(data);
		
	//	By lamba function (parsing needed when date is in format dd-mm-yyyy)
		Collections.sort(data,(o1,o2)->{
			int date = LocalDate.parse(o1.get(4)).compareTo(LocalDate.parse(o2.get(4)));
			  if(date==0) {
				 int time =LocalTime.parse(o1.get(5)).compareTo(LocalTime.parse(o2.get(5)));
				 return time;
			  }
			return date;
		});
		
		System.out.println(data);
	
//	//By comparing 
//      data.sort(Comparator.comparing((List<String> e)->e.get(4)).thenComparing(e->e.get(5)));
//      System.out.println(data);
//	}

}
}

//By customComparator
class MycustomComparator implements Comparator<List<String>>{

	@Override
	public int compare(List<String> o1, List<String> o2) {
		// TODO Auto-generated method stub
		int date = o1.get(4).compareTo(o2.get(4));
		  if(date==0) {
			 int time =o1.get(5).compareTo(o2.get(5));
			 return time;
		  }
		return date;
	}
	
}
