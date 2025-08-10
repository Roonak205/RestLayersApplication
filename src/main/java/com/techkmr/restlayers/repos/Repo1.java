package com.techkmr.restlayers.repos;
import java.util.ArrayList;

import org.springframework.stereotype.Repository;
@Repository
public class Repo1 {

	public boolean IsValidUser(int UserId) {
	ArrayList<Integer> UserIds= new ArrayList<Integer>();
	    UserIds.add(5);
	    UserIds.add(6);
	    UserIds.add(8);
	    UserIds.add(9);
	    return UserIds.contains(UserId);
	    
	}   
	  
}
