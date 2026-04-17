package com.nit.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.nit.config.AppConfig;
import com.nit.sbeans.College;
import com.nit.sbeans.Department;
import com.nit.sbeans.Professor;


public class AppMain {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(AppConfig.class);
		Professor professor=ctx.getBean("pro",Professor.class);
		professor.setName("Rajesh");
		professor.setSubject("(Java)");
		Department department=ctx.getBean("dep",Department.class);
		department.setDeptName("CSE");
		department.setBuilding("Block A");
		College college=ctx.getBean("col",College.class);
		college.setCollegeName("ABC Engineering College");
		System.out.println(college.toString());
		
	}

}
