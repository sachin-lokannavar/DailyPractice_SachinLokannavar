package com.example.beans;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Contact {
	
	
	public Contact() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Contact(Integer conId, String email, String phone, Integer userId) {
		super();
		this.conId = conId;
		this.email = email;
		this.phone = phone;
		this.userId = userId;
	}
	public Contact(int i, String string, String string2, int j) {
		// TODO Auto-generated constructor stub
	}
	@Id
	Integer conId;
	String email;
	String phone;
	Integer userId;

}
