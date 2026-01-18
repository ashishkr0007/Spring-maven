package com.springcore.consijection;

import java.util.List;

public class Person {
private String name;
private int personId;
private Certi certificate;
private List<String> list;

public Person(String name, int personId , Certi certificate, List<String> list) {
	this.name=name;
	this.personId=personId;
	this.certificate=certificate;
	this.list=list;
}

@Override
public String toString() {
	// TODO Auto-generated method stub
	return this.name + " : " + this.personId + " : {"+this.certificate.name+"}" +  ": "  +this.list ;
}
}
