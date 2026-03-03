package com;
import org.MyApis;

/*
# Steps to Convert Java Project into JAR file:-
-----------------------------------------------

- Click on the Project right click on it select export as an option
- Search as JAR In the Wizard
- Select the jar file option under the JAVA folder
- Click on browse to show the path where the jar file should be created in the system
- Name the jar file with the .jar as an extension
- Click on finish

## Java Build Path
- It is the process of showing the path of the jar into the Java Project
- By adding a JAR file to the Java Build Path, we can use the classes and methods present
in that JAR file inside our project.

# Steps to Java Build Path
--------------------------------
- Click on the Project right click on it and select Build Path move the cursor to the right
and select Configure build path
- Click on libraries and click on Add External Jars
- Select the required Jar should be imported into the Project
- Click on finish
*/

public class CustomerDetails {
	private int id;
	private String name;
	private long mobilenumber;
	private String emailid;
	
	public void validateMobileNumber(long mobilenumber) {
		MyApis myApis= new MyApis();
		int length = myApis.findTheLengthOfTheNumber(mobilenumber);
		
		
		if(length==10) {
			System.out.println("Valid Mobile Number");
			this.mobilenumber=mobilenumber;
		}
		else {
			System.out.println("Invalid Mobile Number");
		}
		
	}
	
	public void validemail(String email) {
		MyApis myApis= new MyApis();
		myApis.validEmail(email);
	}
	
	public static void main(String[] args) {
		CustomerDetails customerDetails = new CustomerDetails();
		customerDetails.validateMobileNumber(8287009496l);
		customerDetails.validemail("setu@gmail.com");
		
		
	}

}
