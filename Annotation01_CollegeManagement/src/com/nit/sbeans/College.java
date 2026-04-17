package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("col")
public class College {
private String collegeName;
private Professor professor;
private Department department;
public void setCollegeName(String collegeName) {
	this.collegeName = collegeName;
}
@Autowired
public void setProfessor(Professor professor) {
	this.professor = professor;
}
@Autowired
public void setDepartment(Department department) {
	this.department = department;
}
@Override
public String toString() {
	return  "College: "+collegeName + "\n" +professor + "\n" + department ;
}

}
