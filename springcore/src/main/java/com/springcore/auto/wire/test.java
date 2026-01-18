package com.springcore.auto.wire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.springcore.standalone.collections.Person;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Autowiring");
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/auto/wire/autowireconfig.xml");
		Emp e1 = (Emp) context.getBean("emp1");
		System.out.println(e1);

	}

}
