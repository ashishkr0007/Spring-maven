package com.springcore;

public class Student {
	private int sudentId;
	private String studentName;
	private String studentAddress;
	public int getSudentId() {
		return sudentId;
	}
	public void setSudentId(int sudentId) {
		System.out.println("Setting Student id");
		this.sudentId = sudentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		System.out.println("Setting Student Name");
		this.studentName = studentName;
	}
	public String getStudentAddress() {
		return studentAddress;
	}
	public void setStudentAddress(String studentAddress) {
		System.out.println("Setting Student Address");
		this.studentAddress = studentAddress;
	}
	
	
	public Student(int sudentId, String studentName, String studentAddress) {
		super();
		this.sudentId = sudentId;
		this.studentName = studentName;
		this.studentAddress = studentAddress;
	}
	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Student [sudentId=" + sudentId + ", studentName=" + studentName + ", studentAddress=" + studentAddress
				+ "]";
	}
	
	

	
}
