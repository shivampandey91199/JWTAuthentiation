package com.Shivam.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.Shivam.Model.User;

@Service
public class UserService {

	
	private List<User> store=new ArrayList<>();

	
	
	 public UserService() {
		 store.add(new User(UUID.randomUUID().toString(),"Shivam Pandey","shivampandey91199@gmail.com"));
		 store.add(new User(UUID.randomUUID().toString(),"Mukul Sahu","mukulsahu@gmail.com"));
		 store.add(new User(UUID.randomUUID().toString(),"dev kshirsagar","dev91199@gmail.com"));
		 store.add(new User(UUID.randomUUID().toString(),"Anand Pandey","anandpandey91199@gmail.com"));
		 store.add(new User(UUID.randomUUID().toString(),"Vikram jadav","vikramjadav91199@gmail.com"));
		 store.add(new User(UUID.randomUUID().toString(),"Parth patel","Parthpatel@gmail.com"));
	 }
	 
	 
	 
	 public List<User> getUsers(){
		 return this.store;
	 }
}
