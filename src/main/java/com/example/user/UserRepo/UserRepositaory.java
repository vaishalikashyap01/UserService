package com.example.user.UserRepo;

import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.user.UEntity.UserEntity;
@Repository
public interface UserRepositaory extends JpaRepository<UserEntity, Integer>{

	

}
