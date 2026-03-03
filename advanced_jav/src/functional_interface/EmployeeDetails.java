package functional_interface;

import java.util.ArrayList;
import java.util.List;

public class EmployeeDetails {
	
	private int id;
	private String name;
	private int deptno;
	private String emailId;
	private String gender;
	private double salary;
	
	public EmployeeDetails(int id, String name, int deptno, String emailId, String gender,int salary) {
		super();
		this.id = id;
		this.name = name;
		this.deptno = deptno;
		this.emailId = emailId;
		this.gender = gender;
		this.salary=salary;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getDeptno() {
		return deptno;
	}
	public void setDeptno(int deptno) {
		this.deptno = deptno;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	

	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return " [id=" + id + ", name=" + name + ", deptno=" + deptno + ", salary=" +salary + "]";
	}
	
	
	
	

}
