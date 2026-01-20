package com.eatm.entity;

import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long employeeId;

	
	
	private String name;
	private double salary;
	private String email;
	private String password;
	private String role;
	@OneToOne(cascade=CascadeType.ALL)//whatever we do operation will heppen to the related entities
	private Address address;
	@OneToMany(cascade=CascadeType.ALL)
	private List<Attendence>attendences;
	@OneToMany(cascade=CascadeType.ALL)
	private List<Task> tasks;

	

}
