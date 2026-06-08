package in.siddharth.rest;

import org.springframework.web.bind.annotation.GetMapping;

public class DemoRestController {
	
	@GetMapping("/welcome")
	public String getWelcomeMsg() {
		String msg= "Welcome to RestApi";
		int i= 10/0;
		return msg;
	}

}
