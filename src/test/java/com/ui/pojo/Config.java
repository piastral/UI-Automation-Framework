package com.ui.pojo;

import java.util.Map;

public class Config {

	 //pojo class
	  
	  Map<String ,Environment> environments; // instance variable 

	public Map<String, Environment> getEnvironments() {
		return environments;
	}

	public void setEnvironments(Map<String, Environment> environments) {
		this.environments = environments;
	}
	  
	  
}
