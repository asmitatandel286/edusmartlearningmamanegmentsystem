package com.example.edusmartlearningsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
//import org.apache.catalina.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.edusmartlearningsystem.entity.Student;
import com.example.edusmartlearningsystem.repository.StudentRepository;

@Service
public class CustomUserDetailService implements UserDetailsService{

	@Autowired
	private  StudentRepository studentRepository;
	
//	public CustomUserDetailService(StudentRepository studentRepository) {
//		this.studentRepository=studentRepository;
//	}
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		Student student=studentRepository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("user not found"));
		
		return User.builder()
                .username(student.getEmail())
                .password(student.getPassword()) // For now, plain text
                .roles("STUDENT") // You can later add ROLE column if needed
                .build();
	}

}
