package com.app.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class HomeController 
{
	@GetMapping("/clientAPI")
	public ResponseEntity<String> getDetailsFromThirdPartyAPI()
	{
		
		//synchronous
		RestTemplate rt = new RestTemplate();
		
		//This is nothing but resource ka url/api and we are client who are accessing this API
		String url="https://jsonplaceholder.typicode.com/users";
		
		ResponseEntity<String> data = rt.getForEntity(url, String.class);
		System.out.println(data);
		System.out.println(data.getBody()); // this will only fetch you body
		//return new ResponseEntity(data,HttpStatus.OK);
		
		return ResponseEntity.ok(data.getBody());
		
	}
}
