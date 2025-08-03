package com.NBC.Login.DemoNBCCopy;

import org.springframework.stereotype.Component;

@Component
public class BlLogin implements CBSHostAdapter {

	@Override
	public String login() {
		String user = "Logged in BL";
		System.out.println("User Logged in  "+user);
		return user	;
	}

}
