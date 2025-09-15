package com.Shivam.Controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Shivam.Model.User;
import com.Shivam.Service.UserService;

@RestController
@RequestMapping("/admin")
public class HomeController {

	@Autowired
	private UserService userService;

	// http://localhost:8081/admin/user

	@GetMapping("/user")
	public List<User> getUser() {
		return this.userService.getUsers();
	}
	
	
	@GetMapping("/current-user")
	public String getLoginUser(Principal principal) {
		return principal.getName();
	}
	
	

}
