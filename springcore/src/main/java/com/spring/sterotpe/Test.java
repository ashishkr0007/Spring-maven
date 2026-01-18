package com.spring.sterotpe;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;



public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("StereoType Annotations");
		ApplicationContext context = new ClassPathXmlApplicationContext("com/spring/sterotpe/streotype.xml");
      Student student=context.getBean("beanname",Student.class);
		System.out.println(student);
		System.out.println(student.getAddress());
		
		System.out.println(student.hashCode());
		
		System.out.println("-----------------------");
		
 Student student1=context.getBean("beanname",Student.class);
 System.out.println(student1.hashCode());
}

}