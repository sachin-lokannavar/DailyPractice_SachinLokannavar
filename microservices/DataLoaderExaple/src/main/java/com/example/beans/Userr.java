package com.example.beans;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Userr {
	
	public Userr(int i, String string, String string2) {
		// TODO Auto-generated constructor stub
	}
	@Id
	Integer userId;
	String userName;
	String userAddr;
	public Userr() {
		super();
		// TODO Auto-generated constructor stub
	}
	


	}

	
	
	
	
	
	


