package com.kodnest.serviceLayer1Sp.service;

import org.springframework.stereotype.Service;

@Service
public class ClientService {
	
	public String concatinateNames(String firstName, String lastName) {
		return "Full Name:" + firstName+" "+lastName;
	}
}
