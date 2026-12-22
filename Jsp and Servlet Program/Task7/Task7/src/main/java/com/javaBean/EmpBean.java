package com.javaBean;

import java.io.Serializable;

public class EmpBean implements Serializable 
{
	private String Empid;
	private String Empfname;
	private String Emplname;
	private int EmpSala;
	private String EmpAdd;
	
	public EmpBean() {
		super();
	}
	

	public String getEmpid() {
		return Empid;
	}

	public void setEmpid(String empid) {
		Empid = empid;
	}

	public String getEmpfname() {
		return Empfname;
	}

	public void setEmpfname(String empfname) {
		Empfname = empfname;
	}

	public String getEmplname() {
		return Emplname;
	}

	public void setEmplname(String emplname) {
		Emplname = emplname;
	}

	public int getEmpSala() {
		return EmpSala;
	}

	public void setEmpSala(int empSala) {
		EmpSala = empSala;
	}

	public String getEmpAdd() {
		return EmpAdd;
	}

	public void setEmpAdd(String empAdd) {
		EmpAdd = empAdd;
	}	
}
