package com.techkmr.restlayers.controllors;
import com.techkmr.restlayers.services.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controllor1 {
     @Autowired
	Service1 service;
	@RequestMapping("/login/{UserId}")
	public String Login(@PathVariable int UserId) {
		return this.service.Login(UserId);
	}
}
