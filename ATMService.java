
package com.codegnan.Interfaces;

import com.codegnan.exceptions.InsufficientFundsException;
import com.codegnan.exceptions.InvalidAmountException;
import com.codegnan.exceptions.NotAOperatorException;

public interface ATMService {
	
	
	//to get the user type whether user is operator or normal user.
	public abstract String getUserType() throws NotAOperatorException;

	
	//InsufficientFundsException to withdraw more than your balance
	//InvalidAmountException deposite multiples of 100 and >0
	//InsufficientMachineBalanceException to draw morethan ATM balance
	public abstract double withdrawAmount(double withAmount) throws InsufficientFundsException ,InvalidAmountException,InsufficientFundsException;
	
	
	//to deposite amount will get invalidamountException because we can deposites only multiples of 100
	 public abstract void depositeAmount(double dptAmount) throws InvalidAmountException;
	
	 
	 //to check your account balance
	 public abstract double checkAccountBalancet();
	
	 
	 //to change the pin number
	 public abstract void changePinNumber(int pinNumber);
	 
	
	 //to get the pin number
	 public abstract int getPinNumber();
	 
	
	 //to get the user name
	 public abstract String getUserName();
	 
	
	 //to decrease the number of chances while enter the wrong pin number
	 public abstract void decreaseChances();
	 
	
	 //to get the chance of a pin number
	 public abstract int getChances();
	 
	
	 //to rest the number of chances by the bank operator
	 public  abstract void resetPinChances();
	 
	
	 //to get the mini stmy of am account
	 public abstract void generateMiniStatement();
}
