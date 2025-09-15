package com.Shivam.Controller;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Shivam.Model.JWTRequest;
import com.Shivam.Model.JWTResponse;
import com.Shivam.Security.JWTHelper;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private UserDetailsService userDetailService;

	@Autowired
	AuthenticationManager manager;

	@Autowired
	private JWTHelper helper;

	private Logger logger = LoggerFactory.getLogger(AuthController.class);

	@PostMapping("/login")
	public ResponseEntity<JWTResponse> login(@RequestBody JWTRequest req){
		this.doAuthenticate(req.getemail(), req.getPassword());
		 UserDetails userDetails = userDetailService.loadUserByUsername(req.getemail());
		 String token = this.helper.generateToken(userDetails);
		 
//     JWTResponse response=JWTResponse.builder()
//    		 .jwtToken(token)
//    		 .username(userDetails.getUsername())
//    		 .build();
     JWTResponse response = new JWTResponse(token, userDetails.getUsername());
     
     return ResponseEntity.ok(response);
	}

	private void doAuthenticate(String email, String password) {
		UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(email, password);
		try {
			manager.authenticate(authentication);
		} catch (BadCredentialsException e) {
			 throw new RuntimeException("Invalid UserName Or Password !! ");
		}

	}

}

