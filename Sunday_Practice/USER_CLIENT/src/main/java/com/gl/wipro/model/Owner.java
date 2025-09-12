package com.gl.wipro.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity
public class Owner {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String companyName;
	    private String email;
        private String password;
	    @OneToMany(mappedBy="owner", cascade=CascadeType.ALL)
	    private List<Application> applications;

	    public Owner() {}
	    public Owner(String companyName, String email,String password) {
	        this.companyName = companyName;
	        this.email = email;
	        this.password = password;
	    }
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getCompanyName() {
			return companyName;
		}
		public void setCompanyName(String companyName) {
			this.companyName = companyName;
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
		public List<Application> getApplications() {
			return applications;
		}
		public void setApplications(List<Application> applications) {
			this.applications = applications;
		}

}
