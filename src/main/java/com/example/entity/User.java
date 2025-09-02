package com.example.entity;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.PreUpdate;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

	@Entity
  
	public class User {

	    @Id
	    @GeneratedValue(strategy = GenerationType.AUTO) 
	    private Long id;
	    
	    @NotBlank(message = "Username is required")
	    private String Username;
	    
	    @NotBlank(message = "Email is required")
	    @Email(message = "Enter a valid email address")

	    @Column(nullable = false, unique = true, length = 100)
	    private String Email;
	    
	    @NotBlank(message ="Password is required")
	    @Size(min = 8,max = 15,message ="Password must be 8-15 character long")
	    @Column(nullable = false)
	    private String password;
	    
	    private String confirmPassword
	
	    // Getters & Setters
	    public Long getId() {
	        return id;
	    }
	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getName() {
	        return Username;
	    }
	    public void setName(String name, @NotBlank(message = "Username is required") String Username) {
	        this.Username = Username;
	    }

	    public String getEmail() {
	        return Email;
	    }
	    public void setEmail(String email) {
	        this.Email = email;
	    }

	    public String getPassword() {
	        return password;
	    }
	    public void setPassword(String password) {
	        this.password = password;
	    }

	    public String getConfirmPassword() {
	        return confirmPassword;
	    }
	    public void setConfirmPassword(String confirmPassword) {
	        this.confirmPassword = confirmPassword;
	    }

	    
	  
	}



