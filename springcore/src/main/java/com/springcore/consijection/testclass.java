package com.springcore.consijection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springcore.collections.Emp;

public class testclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("CONSTRUCTOR injection ");
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/consijection/ciconfig.xml");
		Person p = (Person) context.getBean("person");
		System.out.println(p);

		ambiguityAddition add = (ambiguityAddition) context.getBean("add");
		add.doSum();
	}

}
