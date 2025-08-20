package com.example.user.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.user.UEntity.UserEntity;
import com.example.user.UService.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService us;
	
	@GetMapping("/all")
	public List<UserEntity> getUsers(){
return us.getUser();
	}
	
	@GetMapping("/{id}")
	public UserEntity getUserById(@PathVariable Integer id) {
		return (UserEntity) us.getUserId(id);
	}
	@PostMapping("/save")
	public UserEntity save(@RequestBody UserEntity ue) {
		return us.saveUser(ue);
	}
	@DeleteMapping("/{id}")
	public void deleteUser(@PathVariable Integer id) {
		us.delete(id);
	}
	@PutMapping("{id}")
	public UserEntity updateUsers(@RequestBody UserEntity uen,@PathVariable Integer id) {
		return us.updateUser(uen, id);
		
	}
		
	}
