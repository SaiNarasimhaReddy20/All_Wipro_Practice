Microservices : --  Micro + services

There are two types of architecture:

Monolithic  :-- All modules exist in one application (In an application you have different modules like  : - inventory , order , payment , user  , admin ) 
Bank A/c :-- type of a/c , loan a/c  , financial transactions , login as per the different customers or account

20 modules , 30 modules 

Drawbacks of keeping all modules in one application:

1) lot of dependency ( if any update is required in one module we have to keep hold the entire application)
2) Difficulty in testing or debugging -- because of coupling with each other
3) Limited scalability -- resources (increasing the server load) -- may be on festive season the client request may get increased which will increase the load of server (might be we need to scale up the resources (servers) -- it is costly  or scale down)
4) Deployment challenges 
5) No modularity -- Complexity increases
6) Manpower 


Microservice Based Architecture(Advanced Architecture) -- collection of small , loosely coupled services . Each service is 
self contained and implements a single business capability . 
These services communicate with each other through well-defined APIs over HTTP.

User --- App ( Services -- Apis)--- single business capability 
Admin  -- App (Services -- APis)
Inventory -- App
Order --- App 
Payment

Microservice provides different features and has a different mechanism which we can handle using
1) services will run on different port no's  hence there will be less dependency , loosely coupled
2) Circuit Breaker / Fall back  -- if internally one service is calling another service then there may be a fall back(backup) // You can easily check which service is down (metric report(actuator)) -- Prometheus and Grafana are two widely used open-source tools that are frequently deployed together for comprehensive system monitoring and visualization.
3) Load Balancer -- Scaling up the resources /  Scale down the resources
4) Supported Multiple languages

Disadvantage --- resources are costly..

Eureka Server -- Eureka Server is a central component in a microservice architecture, acting as a service registry for dynamic service discovery. It is part of the Spring Cloud Netflix project, which provides tools for building cloud-native applications.
Service Registration:
Service Discovery:
Health Checking:
Load Balancing (in conjunction with clients):
Decentralized Communication:

































package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.beans.User;
import com.example.repo.UserRepo;

import jakarta.annotation.PostConstruct;

@Component
public class UserDataLoader {
	
	@Autowired
	UserRepo repo;
	
	@Autowired
	public UserDataLoader(UserRepo repo) {
		super();
		this.repo = repo;
	}

	
   @PostConstruct
	public void loadDummyData()
	{
		
		
		User user1 = new User(1,"User1","Address1");
		User user2 = new User(2,"User2","Address2");
		User user3 = new User(3,"User3","Address3");
		User user4 = new User(4,"User4","Address4");
		
		
		repo.save(user1);
		repo.save(user2);
		repo.save(user3);
		repo.save(user4);
		
		System.out.println("Data loaded safely");
	}

}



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
public class User {
	
	@Id
	Integer userId;
	String userName;
	String userAddr;
	

}



package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.beans.User;
import com.example.repo.UserRepo;
import com.example.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService service;
	
	@Autowired
	UserRepo repo;
	
	@GetMapping("{userId}")
	public User getUserById(@PathVariable("userId") Integer userId)
	{
		//
		return service.getUserById(userId);
		
	}
	
	@GetMapping("/all")
	public List<User> getAllUsers()
	{
		return (List<User>) repo.findAll();
	}
	
}



package com.example.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.beans.User;

@Repository
public interface UserRepo extends CrudRepository<User , Integer> {

}



package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.beans.User;
import com.example.repo.UserRepo;

@Service
public class UserService {
	
	
	@Autowired
	UserRepo repo;
	
//	@Autowired
//	RestTemplate restTemplate;
	

	
	
	public User getUserById(Integer userId)
	{
		
		User user = repo.findById(userId).get();
		return user;
	}
	

}
