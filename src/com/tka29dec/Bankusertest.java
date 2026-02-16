package com.tka29dec;

public class Bankusertest {
	public static void main(String[] args) {
		Bankuser user= new Bankuser();
		Bankuser user2= new Bankuser();
		user.withdraw(500);
		user.withdraw(800);
		
		user2.withdraw(700);
		
	}
}
