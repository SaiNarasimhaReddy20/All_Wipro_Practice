package com.gl.wipro.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class User {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable=false, unique=true)
	    private String email;

	    @Column(nullable=false)
	    private String password;

	    @Column(nullable=false)
	    private String name;

	    // Bidirectional mappings
	    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	    private List<Comment> comments;

	    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	    private List<Download> downloads;

	    public User() {}
	    public User(String email, String password, String name) {
	        this.email = email;
	        this.password = password;
	        this.name = name;
	    }
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public List<Comment> getComments() {
			return comments;
		}
		public void setComments(List<Comment> comments) {
			this.comments = comments;
		}
		public List<Download> getDownloads() {
			return downloads;
		}
		public void setDownloads(List<Download> downloads) {
			this.downloads = downloads;
		}
        
	    
}
