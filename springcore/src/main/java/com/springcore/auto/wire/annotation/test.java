package com.springcore.auto.wire.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println( "Autowiring" );
        ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/auto/wire/annotation/autowireconfig.xml");
        Emp emp1=(Emp) context.getBean("emp1");
        System.out.println(emp1);
        

	}

}
