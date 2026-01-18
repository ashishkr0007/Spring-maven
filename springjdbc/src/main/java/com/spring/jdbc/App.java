package com.spring.jdbc;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.spring.jdbc.dao.StudentDao;
import com.spring.jdbc.entities.Student;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		System.out.println("My Program strated......");
		// springjdbc -> springTemplate WITH CONFIG
//		ApplicationContext context = new ClassPathXmlApplicationContext("com/spring/jdbc/config.xml");
//		StudentDao studentDao = context.getBean("studentDao", StudentDao.class);


		
//springjdbc->		springTemplate context WITHOUT CONFIG.XML file
	
		ApplicationContext context = new AnnotationConfigApplicationContext(jdbcConfig.class);
		StudentDao studentDao = context.getBean("studentDao", StudentDao.class);
		
		
		
		
		
		
		
		
		
		
		
		
		// INSERT
//		Student student = new Student();
//		student.setId(4567);
//		student.setName("Baban");
//		student.setCity("London");
//		int r = studentDao.insert(student);
//
//		System.out.println("Student Added " + r);

		// UPDATE
//        Student student = new Student(); 
//        student.setId(666);
//        student.setName("RajKumar to Baban");
//        student.setCity("Kokata");
//        int u = studentDao.change(student);
//        System.out.println("Data changed " + u);

		// DELETE
//        int d = studentDao.delete(456);
//        System.out.println("Deleted " + d);

		// FetchingSingleData
//        Student student = studentDao.getStudent(333);
//        System.out.println("Fetching single data " + student);

		// FetchingMUltipleData

		List<Student> students = studentDao.getAllStudents();
		for (Student s : students) {
			System.out.println(s);
		}

//        JdbcTemplate template=context.getBean("jdbcTemplate",JdbcTemplate.class);
//        
//        //insert query
//        String query= "insert into student(id,name,city) values(?,?,?)";
//        //fire query
//        int result = template.update(query,458, "raj", "kanpur");
//        System.out.println("number of record inserted..." + result);
	}
}
