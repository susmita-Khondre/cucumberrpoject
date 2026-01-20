package com.Encapsulation;

public class Bank {

	private String AcountHolderName;
	private float balance;
	private int age;

	public String getAcountHolderName() {
		
		return AcountHolderName;
	}

	public void setAcountHolderName(String acountHolderName) {
		this.AcountHolderName = acountHolderName;
		System.out.println("Customer Name is="+acountHolderName);
	}

	public float getBalance() {
		return balance;
	}

	public void setBalance(float balance) {
		if (balance < 5000) {
			System.err.println("Invalid Balance! Balance mush be greater than 5000");
		} else {
			this.balance = balance;
			System.out.println("Your balance is=" + balance);
		}
	}

	public int getAge() {
		
		return age;
	}

	public void setAge(int age) {
		if(age<18) {
			System.err.println("Sorry! Your are adult You can not open account");
		}else {
			System.out.println("Your age is perfect to open account");
			this.age = age;
		}
	
	}

}
