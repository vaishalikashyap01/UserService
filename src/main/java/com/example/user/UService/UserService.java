package com.example.user.UService;

import java.util.List;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.user.UEntity.UserEntity;
import com.example.user.UserRepo.UserRepositaory;

@Service
public class UserService {
	@Autowired
	private UserRepositaory ur;
public List<UserEntity> getUser(){
	return ur.findAll();
}

public UserEntity getUserId(int id) {
	return (UserEntity) ur.findById(id).orElse(null);
}

public UserEntity saveUser(UserEntity us) {
	return ur.save(us);
}

public void delete(int id) {
	 ur.deleteById(id);
}

public UserEntity updateUser(UserEntity ue, Integer id) {
 UserEntity user= ur.findById(id).orElseThrow();
 user.setName(ue.getName());
 user.setEmail(ue.getEmail());
 user.setEmail(ue.getEmail());
 return ur.save(user);
 
}
	
	
}
