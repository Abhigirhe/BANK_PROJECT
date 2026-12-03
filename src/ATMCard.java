//ATMCard.java
package com.nit.hk.spec;

import com.nit.hk.exceptions.InvalidAmountException;
import com.nit.hk.exceptions.InsufficientFundsException;

public interface ATMCard {

	public String deposit(double amt)
			throws InvalidAmountException;
			
	public String withdraw(double amt)
			throws InvalidAmountException, InsufficientFundsException;
			
	public void currentBalance();		

	public String transferAmount(ATMCard destCard, double amt)
			throws InvalidAmountException, InsufficientFundsException;
}