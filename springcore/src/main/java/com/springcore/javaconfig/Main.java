package com.springcore.javaconfig;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;



public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Without XML file");
		ApplicationContext context = new AnnotationConfigApplicationContext(javaconfig.class);
       Student student=context.getBean("temp",Student.class);
		System.out.println(student);
		student.study();
	}

}
