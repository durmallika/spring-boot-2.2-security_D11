package com.cubic.service;

import com.cubic.controller.SignupDTO;
import com.cubic.dao.SignupRepository;
import com.cubic.dao.entity.SignupEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

//import static org.junit.Assert.assertNotNull;
//import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SignupServiceImplTest {
	
	
	@Mock
	private SignupRepository signupDao;
	
	@Mock
	private PasswordEncoder passwordEncoder;
	
	@InjectMocks
	private SignupServiceImpl signupServiceImpl;
	
	@Test
	public void testFindByUsernameWhenExist() {
		SignupEntity entity=new SignupEntity();
		//stubbing 
		Mockito.when(signupDao.findByUsername("Prathana")).thenReturn(Optional.of(entity));
		boolean result=signupServiceImpl.findByUsername("Prathana");
		assertEquals(true, result);
	}
	
	@Test
	public void testFindByUsernameWhenNotExist() {
		//stubbing 
		Mockito.when(signupDao.findByUsername("Prathana")).thenReturn(Optional.empty());
		boolean result=signupServiceImpl.findByUsername("Prathana");
		assertEquals(false, result);
	}
	
	
	@Test
	public void testFindAllNotEmpty() {
		
		//Test Fixtures
		List<SignupEntity> list =new ArrayList<SignupEntity>();
		SignupEntity entity1=new SignupEntity();
		entity1.setUsername("nagen");
		entity1.setEmail("nagen@gmail.com");

		SignupEntity entity2=new SignupEntity();
		entity2.setUsername("ashish");
		entity2.setEmail("ashish@gmail.com");
		list.add(entity1);
		list.add(entity2);
		//stubbing 
		Mockito.when(signupDao.findAll()).thenReturn(list);
		List<SignupDTO> result=signupServiceImpl.findAll();
		assertNotNull(result);
		assertTrue(result.size()==2);
		assertEquals("nagen", result.get(0).getUsername());
		assertEquals("ashish@gmail.com", result.get(1).getEmail());
		
		verify(signupDao, times(1)).findAll();
	    verifyNoMoreInteractions(signupDao);		
	}
	
	@Test
	public void testFindAllEmpty() {
		//Test Fixtures
		List<SignupEntity> list =new ArrayList<SignupEntity>();
		//stubbing 
		Mockito.when(signupDao.findAll()).thenReturn(list);
		List<SignupDTO> result=signupServiceImpl.findAll();
		assertNotNull(result);
		assertTrue(result.size()==0);
		verify(signupDao, times(1)).findAll();
	    verifyNoMoreInteractions(signupDao);		
	}
	

}
