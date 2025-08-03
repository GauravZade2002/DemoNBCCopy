package com.NBC.Login.DemoNBCCopy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoNbcCopyApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(DemoNbcCopyApplication.class, args);
	}

	
	
	//injecting dependency for the bean class Login 
	// so that it will make Login class mandatory while running the bean class
	// there are two ways to achieve dependency
	
	//using @autowired annotation also called field injection
	@Autowired
	private CBSHostAdapter lognbc;
	// Using constructor
//	public DemoNbcCopyApplication(Login l) {
//		this.lognbc=l;
//	}
	
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		String user = lognbc.login();
		System.out.println("logged in is "+user);
		
	}

}
