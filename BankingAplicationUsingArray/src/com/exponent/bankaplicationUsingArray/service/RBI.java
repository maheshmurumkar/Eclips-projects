package com.exponent.bankaplicationUsingArray.service;

import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidAcOpeningBalance;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidAdhar;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidContNum;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidEmail;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidPanNum;

public interface RBI {

	void createAccount() throws InvalidAcOpeningBalance, InvalidContNum, InvalidAdhar, InvalidPanNum, InvalidEmail ;
	void showAccountDetails() ;
	void showAcoountBalance();
	void withdrowMoney();
	void depositMoney();
	void updateAccountDetails() throws InvalidContNum, InvalidEmail;
	
}

