package in.siddharth.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserRestController {
	
	@GetMapping("/user/{userId}")
	public String getUserName (@PathVariable("userId") Integer userId) throws Exception{
		
		if(userId==100) {
			return "sidd";
		}else if(userId==200) {
			return "anicka";
		}else {
			throw new Exception("User Not Found");
		}
	}

}
