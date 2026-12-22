package com.register.bean;

import java.io.Serializable;

public class registerBean implements Serializable
{
	private String name;
	private String Email;
	private String Password;
	private String Mobile;
	private String Addess;
	
	
	public registerBean() {
		super();
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return Email;
	}


	public void setEmail(String email) {
		Email = email;
	}


	public String getPassword() {
		return Password;
	}


	public void setPassword(String password) {
		Password = password;
	}


	public String getMobile() {
		return Mobile;
	}


	public void setMobile(String mobile) {
		Mobile = mobile;
	}


	public String getAddess() {
		return Addess;
	}


	public void setAddess(String addess) {
		Addess = addess;
	}
	
	
	
	
	

}
