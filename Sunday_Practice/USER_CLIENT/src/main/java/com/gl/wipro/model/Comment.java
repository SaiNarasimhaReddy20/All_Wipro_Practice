package com.gl.wipro.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Comment {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(length=2000)
	    private String text;

	    private int rating;

	    @ManyToOne
	    @JoinColumn(name="user_id", nullable=false)
	    private User user;

	    @ManyToOne
	    @JoinColumn(name="app_id", nullable=false)
	    private Application application;

	    public Comment() {}
	    public Comment(String text, int rating, User user, Application application) {
	        this.text = text;
	        this.rating = rating;
	        this.user = user;
	        this.application = application;
	    }
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getText() {
			return text;
		}
		public void setText(String text) {
			this.text = text;
		}
		public int getRating() {
			return rating;
		}
		public void setRating(int rating) {
			this.rating = rating;
		}
		public User getUser() {
			return user;
		}
		public void setUser(User user) {
			this.user = user;
		}
		public Application getApplication() {
			return application;
		}
		public void setApplication(Application application) {
			this.application = application;
		}
	    

}
