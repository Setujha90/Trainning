package org;

public class MyApis {
		
	public int findTheLengthOfTheNumber(long number) {
		int length=0;
		while(number>0) {
			length++;
			number=number/10;
		}
		
		return length;
	}
	
	public void validEmail(String email) {
		if(email.contains("@gmail.com")) {
			System.out.println("Valid email id");
		}
		else {
			System.out.println("Not valid email");
		}
	}
	
//	public static void main(String[] args) {
//		MyApis ap = new MyApis();
//		int res = ap.findTheLengthOfTheNumber(344);
//		System.out.println(res);
//		
//		ap.validEmail("setukrjha9040@gmail.com");
//		
//	}
}
