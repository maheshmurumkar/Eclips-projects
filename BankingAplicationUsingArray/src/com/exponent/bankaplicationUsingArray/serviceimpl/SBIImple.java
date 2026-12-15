package com.exponent.bankaplicationUsingArray.serviceimpl;

import java.io.IOException;
import java.util.Scanner;

import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidAcOpeningBalance;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidAdhar;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidContNum;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidEmail;
import com.exponent.bankaplicationUsingArray.ExcepHandling.InvalidPanNum;
import com.exponent.bankaplicationUsingArray.service.RBI;
import com.exponent.bankaplicationUsingArray.validation.FileOperation;
import com.exponent.bankaplicationUsingArray.validation.Validation;
import com.exponent.bankingaplicationUsingArray.model.Account;
import com.exponent.bankingaplicationUsingArray.model.Constant;

public class SBIImple implements RBI {
	Scanner sc = new Scanner(System.in);
	Account[] arrayOfAc = new Account[Constant.maxsize];
	Account ac = new Account();
	boolean accreated = false;

	@Override
	public void createAccount() {
		System.out.println("Enter the no of Accounts you want to add: ");
		int count = sc.nextInt();
		sc.nextLine();
		for (int i = 0; i < count; i++) {
			Account ac = new Account();
			System.out.println("Enter Your Name");
			ac.setName(sc.nextLine());
			while(true) {
			System.out.println("Enter Your Adhar Card No");
			try {
				ac.setAdharCardNo(Validation.adharNum());
				break;
			} catch (InvalidAdhar e) {
				System.out.println(e.getMessage());
			}
			}
			while(true) {
				System.out.println("Enter Your Pan Card No");
				try {
					ac.setPanCardNo(Validation.pannum());
					break;
				} catch (InvalidPanNum e1) {
					System.out.println(e1.getMessage());
				}
				}
			while(true) {
			System.out.println("Enter Your Contact No");
			try {
				ac.setContact(Validation.contNum());
				break;
			} catch (InvalidContNum e) {
				System.out.println(e.getMessage());
			}
			}
			while(true) {
			System.out.println("Enter Your Email Id");
			try {
				ac.setEmailId(Validation.email());
				break;
			} catch (InvalidEmail e) {
				System.out.println(e.getMessage());
			}
			}
			while(true) {
			System.out.println("Enter Your Account opening Balance");
			try {
				ac.setAccBalance(Validation.accBal());
				break;
			} catch (InvalidAcOpeningBalance e) {
				System.out.println(e.getMessage());
			}
			}
			System.out.println("This is Your Acc No");
			ac.setAccNo(Validation.accNum());
			System.out.println("Your acc num is: " + ac.getAccNo());
			try {
				FileOperation.saveAcoountDetails(ac);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			arrayOfAc[i] = ac;
			accreated = true;
		}
	}

	@Override
	public void showAccountDetails()  {
		
			System.out.println("Enter Your Acc No");
			double enteredaccno = sc.nextDouble();
			sc.nextLine();
			boolean acfound = false;
			for (Account ac : arrayOfAc) {
				if (ac != null && enteredaccno == ac.getAccNo()) {
					System.out.println(ac);
					acfound = true;
					
					boolean flag=true;
					while(flag) {
					System.out.println("Do You want to see other acc details");
					System.out.println("__________________________");
					System.out.println("|1| YES                  |");
					System.out.println("|2| BACK TO MAIN         |");
					System.out.println("|_|______________________|");
					System.out.println(" Please Enter your Choice ");
					int ch = sc.nextInt();
					sc.nextLine();
					switch (ch) {
					case 1:
						System.out.println("Enter Your Acc No");
						 enteredaccno = sc.nextDouble();
						 acfound = false;
						for (Account acc : arrayOfAc) {
							if (acc != null && enteredaccno == acc.getAccNo()) {
								System.out.println(acc);}
								acfound = true;}
						break;
						case 2:
							flag=false;
						break;
							}		
				}
			}
			}if (!acfound) {
				System.out.println("Invalid account number");
			}
		
		else {
			System.out.println("You need to create account first");
			
		}
	}

	@Override
	public void showAcoountBalance()  {
		
			System.out.println("Enter Your Acc No");
			double enteredaccno = sc.nextDouble();
			sc.nextLine();
			boolean acfound = false;
			for (Account ac : arrayOfAc) {
				if (ac != null && enteredaccno == ac.getAccNo()) {
					System.out.println(ac.getAccBalance());
					acfound = true;
					
					boolean flag=true;
					while(flag) {
					System.out.println("Do You want to see other acc Balance");
					System.out.println("__________________________");
					System.out.println("|1| YES                  |");
					System.out.println("|2| BACK TO MAIN         |");
					System.out.println("|_|______________________|");
					System.out.println(" Please Enter your Choice ");
					int ch = sc.nextInt();
					sc.nextLine();
					switch (ch) {
					case 1:
						System.out.println("Enter Your Acc No");
						 enteredaccno = sc.nextDouble();
						 acfound = false;
						for (Account acc : arrayOfAc) {
							if (acc != null && enteredaccno == acc.getAccNo()) {
								System.out.println(acc.getAccBalance());}
								acfound = true;}
						break;
						case 2:
							flag = false;
						break;
					}
					}	
				}
			}
			if (!acfound) {
				System.out.println("Invalid account number");
			}
		else {
			System.out.println("You need to create account first");
			
		}
	}

	@Override
	public void withdrowMoney() {
		
			System.out.println("Enter Your Acc No");
			double enteredaccno = sc.nextDouble();
			boolean acfound = false;
			for (Account ac : arrayOfAc) {
				if (ac != null && enteredaccno == ac.getAccNo()) {
					System.out.println("Enter Amount you want to withdrow in your account");
					double withdrow = sc.nextDouble();
					sc.nextLine();
					if (withdrow > 0 && withdrow<=ac.getAccBalance()) {
						double updatedbalance = ac.getAccBalance() - withdrow;
						System.out.println("You have succefully withdrow : " + withdrow + " rs from your account");
						System.out.println("Your remaining balance is : " + updatedbalance + " rs");
						ac.setAccBalance(updatedbalance);
						
					}else {
					System.out.println("You shoud Withdrow amount greater than and less than your account balance");}
				}acfound = true;
			}
			if (!acfound) {
				System.out.println("Invalid account number");
			}
		 else {
			System.out.println("You need to create account first");
			
		}
	}

	@Override
	public void depositMoney() {
	
			System.out.println("Enter Your Acc No");
			double enteredaccno = sc.nextDouble();
			boolean acfound = false;
			for (Account ac : arrayOfAc) {
				if (ac != null && enteredaccno == ac.getAccNo()) {
					System.out.println("Enter Amount you want to Deposit in your account");
					double deposit = sc.nextDouble();
					if (deposit > 0) {
						double updatedbalance = ac.getAccBalance() + deposit;
						System.out.println("You have succefully Deposited : " + deposit + " rs into your account");
						System.out.println("Your balance is : " + updatedbalance + " rs");
						ac.setAccBalance(updatedbalance);
						
					}else {
					System.out.println("You shoud Deposit amount greater than 0");
					}
				}acfound = true;
			
			}if (!acfound) {
				System.out.println("Invalid account number");
			}
		 else {
			System.out.println("You need to create account first");
		
		}
	}

	@Override
	public void updateAccountDetails(){
	
			System.out.println("Enter Your Acc No");
			double enteredaccno = sc.nextDouble();
			boolean acfound = false;
			for (Account ac : arrayOfAc) {
				if (ac != null && enteredaccno == ac.getAccNo()) {
					System.out.println("Which field you want to Update");
					System.out.println("__________________________");
					System.out.println("|1| Name                 |");
					System.out.println("|2| Email Id             |");
					System.out.println("|3| Contact number       |");
					System.out.println("|_|______________________|");
					System.out.println(" Please Enter your Choice ");
					int ch = sc.nextInt();
					switch (ch) {
					case 1:
						System.out.println("Enter new name");
						ac.setName(sc.next());
						System.out.println("Name updated succesfully");
						break;
					case 2:
						while(true) {
						System.out.println("Enter new Email Id");
						try {
							ac.setEmailId(Validation.email());
							break;
						} catch (InvalidEmail e) {
							System.out.println(e.getMessage());
						}
						}
						System.out.println("Email Id updated succesfully");
						break;
					case 3:
						while(true) {
						System.out.println("Enter new Contact No");
						try {
							ac.setContact(Validation.contNum());
							break;
						} catch (InvalidContNum e) {
							System.out.println(e.getMessage());
						}
						}
						System.out.println("Contact no updated succesfully");
						break;

					}
				}
				
			}if (!acfound) {
				System.out.println("Invalid account number");
			}

		else {
			System.out.println("You need to create account first");
			
		}
	}
}
