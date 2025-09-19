package com.cubic.service.security;

import com.cubic.dao.SignupRepository;
import com.cubic.dao.entity.SignupEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
  
  @Autowired
  private SignupRepository signupDao;
  
  @Autowired
  PasswordEncoder encoder;
  
  
  @Override
  @Transactional
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	  Optional<SignupEntity> optional= signupDao.findByUsername(username);
	  if (!optional.isPresent()) {
		  throw new UsernameNotFoundException("User Not Found with username: " + username);
	  }
	  SignupEntity signup =optional.get();
	  signup.setPassword(signup.getPassword());
	  //return UserDetailsImpl.build(signup);
	  List<GrantedAuthority> authorities =new ArrayList<>();
	  authorities.add( new SimpleGrantedAuthority(signup.getRole()));
	  return new org.springframework.security.core.userdetails.User(username , signup.getPassword(),authorities);
  }

}
