package com.exponent.bankingaplicationUsingArray.model;

public class Account {
	private long accNo;
	private String name;
	private String adharCardNo;
	private String panCardNo;
	private long contact;
	private String emailId;
	private double accBalance;
	
	public long getAccNo() {
		return accNo;
	}
	public void setAccNo(long accNo) {
		this.accNo = accNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAdharCardNo() {
		return adharCardNo;
	}
	public void setAdharCardNo(String adharCardNo) {
		this.adharCardNo = adharCardNo;
	}
	public String getPanCardNo() {
		return panCardNo;
	}
	public void setPanCardNo(String panCardNo) {
		this.panCardNo = panCardNo;
	}
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact = contact;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public double getAccBalance() {
		return accBalance;
	}
	public void setAccBalance(double accBalance) {
		this.accBalance = accBalance;
	}
	@Override
	public String toString() {
		return "Account Details\nAccNo       = " + accNo + ",\nName        = " + name + ",\nAdharCardNo = " + adharCardNo + ",\nPanCardNo   = "
				+ panCardNo + ",\nContact     = " + contact + ",\nEmailId     = " + emailId + ",\nAccBalance  = " + accBalance + "";
	}
	
	

}
