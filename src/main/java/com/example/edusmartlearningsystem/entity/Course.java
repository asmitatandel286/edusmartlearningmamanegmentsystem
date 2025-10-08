package com.example.edusmartlearningsystem.entity;


import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Course {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String description;
	private String duration;
	private String price;
	
	@ManyToOne
	private Mentor mentor;
	
	@ManyToMany(mappedBy = "enrollCourse")
	private List<Student> students;
	
}
