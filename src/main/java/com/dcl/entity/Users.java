package com.dcl.entity;


import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PreUpdate;
import lombok.Data;

@Data
@Entity
public class Users {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer userId;
	
	@Column(unique = true)
	private String email;
	
	
	private String password;
	
	private String userName;
	
	@CreationTimestamp
	@Column(updatable  = false)
	private LocalDateTime createdAt;
	
	private LocalDateTime modifiedAt;
	
	
	@PreUpdate
	public void setModifiedAt() {
		this.modifiedAt=LocalDateTime.now();
	}

}
