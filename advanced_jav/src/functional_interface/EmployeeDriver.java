package functional_interface;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.*;

public class EmployeeDriver {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		List<EmployeeDetails> list = new ArrayList<>();
		
	    list.add(new EmployeeDetails(101, "Rahul Sharma", 10, "rahul@company.com", "Male",10000));
        list.add(new EmployeeDetails(102, "Priya Singh", 20, "priya@company.com", "Female",50000));
        list.add(new EmployeeDetails(103, "Amit Verma", 10, "amit@company.com", "Male",30000));
        list.add(new EmployeeDetails(104, "Sneha Patel", 30, "sneha@company.com", "Female",5000));
        list.add(new EmployeeDetails(105, "Vikram Rao", 20, "vikram@company.com", "Male",15000));
        list.add(new EmployeeDetails(106, "Neha Gupta", 30, "neha@company.com", "Female",100000));
        list.add(new EmployeeDetails(107, "Arjun Mehta", 40, "arjun@company.com", "Male",1000));
        list.add(new EmployeeDetails(108, "Pooja Nair", 40, "pooja@company.com", "Female",25000));
        list.add(new EmployeeDetails(109, "Karan Das", 50, "karan@company.com", "Male",100000));
        list.add(new EmployeeDetails(110, "Anjali Roy", 50, "anjali@company.com", "Female",8000));
        
////        //1.display the details of the all the employees
////        list.forEach(e -> System.out.println(e.toString()));
////        Employee Name :- ABC
// //         Employee Salary :- 50000
////        System.out.println();
////        
////        //2.display the details of the employee if the salary is greater than 15000
//          list.stream().filter(e-> e.getSalary()>15000).forEach(e -> {
//        	  System.out.println("Employee Name :-"+ e.getName());
//        	  System.out.println("Employee Salary :-"+ e.getSalary());
//          }) ;
//          
//          list.stream().filter(e-> e.getSalary()>15000).forEach(System.out::println) ;
////        
//        System.out.println();
//        //3.display the count of male employees and female employees
        long maleCount = list.stream()
                .filter(e -> e.getGender().equalsIgnoreCase("Male"))
                .count();
//
//        long femaleCount = list.stream()
//                  .filter(e -> e.getGender().equalsIgnoreCase("Female"))
//                  .count();
//
//        System.out.println("Male employees: " + maleCount);
//        System.out.println("Female employees: " + femaleCount);
//        
//        System.out.println();
//        //4.Display the details of the employees in sorting order based on salary
//        list.sort((a,b)-> a.getSalary()-b.getSalary());
//        list.forEach(e->System.out.println(e.toString()));
        
   //     System.out.println();
//        //5.display the details of the employee if deptno is 10 and increase the salary upto 10%
//        list.stream().filter(e->e.getDeptno()==10).forEach(e->{
//        	int inc = new Random().nextInt(11);
//        	System.out.println(inc);
//        	double updatedSal = e.getSalary()+ (inc/100.0)*e.getSalary();
//        	System.out.println("Updated Salary: "+updatedSal);
//        	
//        });
//        
//        System.out.println();
//        //6.display the details of the employees who's salary is max
//        EmployeeDetails maxEmp =
//                list.stream()
//                    .max((a, b) -> Double.compare(a.getSalary(), b.getSalary()))
//                    .get();
//        list.stream()
//        .filter(e -> e.getSalary() == maxEmp.getSalary())
//        .forEach(e-> System.out.println(e.toString()));
//        
//        System.out.println();
//        
//        //7.display the details of the employees who's salary is min
//        EmployeeDetails minEmp=list.stream().min((a,b)->a.getSalary()-b.getSalary()).get();
//        list.stream()
//        .filter(e -> e.getSalary() == minEmp.getSalary())
//        .forEach(e-> System.out.println(e.toString()));
        
        
        
        
        
        
//        // Common functional interfaces
//        Consumer<EmployeeDetails> print = e -> System.out.println(e);
//
//        Predicate<EmployeeDetails> salaryGT15000 = e -> e.getSalary() > 15000;
//        Predicate<EmployeeDetails> dept10 = e -> e.getDeptno() == 10;
//        Predicate<EmployeeDetails> male = e -> e.getGender().equalsIgnoreCase("Male");
//        Predicate<EmployeeDetails> female = e -> e.getGender().equalsIgnoreCase("Female");
//
//        Supplier<Integer> percentSupplier = () -> new Random().nextInt(11);
//        Function<EmployeeDetails, Integer> salaryFunction = e->e.getSalary();
//
//        // 1. display all employees
//        System.out.println("1. All Employees");
//        list.forEach(print);
//
//        // 2. salary > 15000
//        System.out.println("\n2. Salary > 15000");
//        for (EmployeeDetails e : list)
//            if (salaryGT15000.test(e))
//                print.accept(e);
//
//        // 3. count male & female
//        int maleCount = 0, femaleCount = 0;
//        for (EmployeeDetails e : list) {
//            if (male.test(e)) maleCount++;
//            if (female.test(e)) femaleCount++;
//        }
//        System.out.println("\n3. Gender Count");
//        System.out.println("Male: " + maleCount);
//        System.out.println("Female: " + femaleCount);
//
//        // 4. sort by salary
//        System.out.println("\n4. Sorted by Salary");
//        list.sort((a, b) -> (int) (salaryFunction.apply(a) - salaryFunction.apply(b)));
//        list.forEach(print);
//
//        // 5. dept 10 → increase salary upto 10%
//        System.out.println("\n5. Dept 10 salary increment");
//        for (EmployeeDetails e : list) {
//            if (dept10.test(e)) {
//                int inc = percentSupplier.get();
//                double updated = e.getSalary() * (1 + inc / 100.0);
//                System.out.println(e.getName() + " inc%=" + inc + " updated=" + updated);
//            }
//        }
//
//        // 6. max salary employees
//        System.out.println("\n6. Max Salary Employees");
//        double max = Double.MIN_VALUE;
//        for (EmployeeDetails e : list)
//            if (salaryFunction.apply(e) > max)
//                max = salaryFunction.apply(e);
//
//        for (EmployeeDetails e : list)
//            if (e.getSalary() == max)
//                print.accept(e);
//
//        // 7. min salary employees
//        System.out.println("\n7. Min Salary Employees");
//        double min = Double.MAX_VALUE;
//        for (EmployeeDetails e : list)
//            if (salaryFunction.apply(e) < min)
//                min = salaryFunction.apply(e);
//
//        for (EmployeeDetails e : list)
//            if (e.getSalary() == min)
//                print.accept(e);
		
		
		

				File file = new File("Employee.txt"); // create the Employee.txt in the same directory where .java file exist
		File file1 = new File("c://Employee.txt"); // create the Employee.txt in the c directory
		
		
		if(file.createNewFile()) {
			System.out.println("A new file is created");
		}
		else {
			System.out.println("No file was created");
		}
        // wpt details of all employees after increasing the salary by 5 %
        list.stream()
        .peek(e -> e.setSalary(e.getSalary() + e.getSalary() * .05))
        .forEach(System.out::println); 
        System.out.println();
        
        System.out.println(list);
        
        //remove the dublicate employee which have same dept number
        
        //list.stream().forEach(System.out::println);
//		FileWriter file = new FileWriter("Employee.txt"); // use to write in the file and also used to create the file with path name
//		file.write("Male count: "+ maleCount); //writer is the method which is use to write the data on the file
//		
//		file.close(); //Close method is used to commit the data and close the connection b/w java file and the text file
//	
//		FileWriter empdetails = new FileWriter("MaxSalemp.txt");
//		empdetails.write("Employee Name: "+maxEmp.getName());
//		empdetails.close();
        
        FileWriter updatedEmp = new FileWriter("UpdatedEmp.txt");
	updatedEmp.write(list.toString());
		updatedEmp.close();
		
		
		
	}
	
	


	

}
