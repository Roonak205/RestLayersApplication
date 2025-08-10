package com.techkmr.restlayers.services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.techkmr.restlayers.repos.*;
@Service
public class Service1 {
	@Autowired
	Repo1 repo;
	public String Login(int Id) {
		boolean x =repo.IsValidUser(Id);
		
		if(x == true) {
			return Id + " This is a Valid User";
		}
		else
			return "Invalid User " + Id;
	}

}
