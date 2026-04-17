package com.nit.sbeans;

import org.springframework.stereotype.Component;

@Component("pro")
public class Professor {
private String name;
private String subject;
public void setName(String name) {
	this.name = name;
}
public void setSubject(String subject) {
	this.subject = subject;
}
@Override
public String toString() {
	return  "Professor: "+name  +" Subject: "+ subject ;
}

}
