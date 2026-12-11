package com.demo.TheFitClub.model;

import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "login")
public class Login {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int login_id;
	@NotBlank
	@Column(unique = true)
	private String userName;
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	@Size(min = 6, max = 100)
	private String password;
	private String role;
	public Login() {
		super();
	}
	public Login(int login_id, String userName, String password, String role) {
		super();
		this.login_id = login_id;
		this.userName = userName;
		this.password = password;
		this.role = role;
	}
	public int getLogin_id() {
		return login_id;
	}
	public void setLogin_id(int login_id) {
		this.login_id = login_id;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	@Override
	public String toString() {
		return "login [login_id=" + login_id + ", userName=" + userName + ", password=" + password + ", role=" + role
				+ "]";
	}
	
	
}
