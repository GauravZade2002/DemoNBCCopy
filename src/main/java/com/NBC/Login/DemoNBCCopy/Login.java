package com.NBC.Login.DemoNBCCopy;

import org.springframework.stereotype.Component;

@Component
public class Login implements CBSHostAdapter{
	@Override
	public String login() {
		String user = "NBCTCS";
		System.out.println("User logged in "+user);
		return user;
	}
}
