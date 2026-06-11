package com.nobitha.SpringJDBCExample;

import com.nobitha.SpringJDBCExample.model.Student;
import com.nobitha.SpringJDBCExample.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcExampleApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringJdbcExampleApplication.class, args);

		Student s = context.getBean(Student.class);
		s.setRollNum(108);
		s.setName("Chitra");
		s.setMarks(96);
		System.out.println(s.toString());

		Student s1 = context.getBean(Student.class);
		s1.setRollNum(109);
		s1.setName("Chitra_Pinna");
		s1.setMarks(90);
		System.out.println(s1.toString());

		StudentService service = context.getBean(StudentService.class);

		service.addStudent(s);
		service.addStudent(s1);

		List<Student> students = service.getStudents();
		System.out.println(students);
	}

}
