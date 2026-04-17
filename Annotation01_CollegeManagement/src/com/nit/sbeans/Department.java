package com.nit.sbeans;

import org.springframework.stereotype.Component;

@Component("dep")
public class Department {
private String deptName;
private String building;

public void setDeptName(String deptName) {
	this.deptName = deptName;
}

public void setBuilding(String building) {
	this.building = building;
}
@Override
public String toString() {
	return  "Department: "+deptName + " Builing:" + building ;
}

}
