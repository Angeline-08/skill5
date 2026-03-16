package com.klu;

import org.springframework.stereotype.Component;

@Component
public class Certification {
	private int id = 101;
	private String name = "Spring Certification";
	private String dateOfCompletion = "2026-02-15";

	public int getId() {
		return id;
	    }

	public String getName() {
	     return name;
	    }

	public String getDateOfCompletion() {
	     return dateOfCompletion;
	    }

	@Override
	public String toString() {
		return "Certification [id=" + id +
	    ", name=" + name +
	    ", dateOfCompletion=" + dateOfCompletion + "]";
	    }
}

	


