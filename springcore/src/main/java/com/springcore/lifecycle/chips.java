package com.springcore.lifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class chips {
	private String type;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public chips() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "chips [type=" + type + "]";
	}
@PostConstruct
	public void start() {
		System.out.println("Starting method: init");
	}
@PreDestroy
	public void end() {
		System.out.println("End method: Destroy");
	}

}
