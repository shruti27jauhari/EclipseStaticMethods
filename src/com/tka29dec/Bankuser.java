package com.tka29dec;

public class Bankuser {
	static int balance=1000;
	
	void withdraw(int amount) {
		if(balance>=amount) {
			balance-=amount;
			System.out.println("withdraw "+amount+" Succesfully");
		}
		else {
			System.out.println("insufficient balance");
		}
	}
}
