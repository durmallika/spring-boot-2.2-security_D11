package com.cubic.dao;

import com.cubic.dao.entity.SignupEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SignupRepository extends JpaRepository<SignupEntity, Integer> {
	
	public Optional<SignupEntity> findByUsername(String username);
	public Optional<SignupEntity>  findByUsernameAndPassword(String username,String password);
}
