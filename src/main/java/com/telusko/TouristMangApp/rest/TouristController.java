package com.telusko.TouristMangApp.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.TouristMangApp.exception.TouristNotFoundException;
import com.telusko.TouristMangApp.model.Tourist;
import com.telusko.TouristMangApp.service.ITouristService;

@RestController
@RequestMapping("/api")
public class TouristController 
{
	@Autowired
	private ITouristService service;
	
	@PostMapping("/register")
	public ResponseEntity<String> addTouristInfo(@RequestBody Tourist tourist)
	{
		
			String status =service.registerTourist(tourist);
			return new ResponseEntity<String>(status, HttpStatus.CREATED);
		
	}
	
	@GetMapping("/getalltourist")
	public ResponseEntity<?> getTouristsInfo()
	{
		
			List<Tourist> tourists = service.fetchAllTourist();
			return new ResponseEntity<>(tourists, HttpStatus.OK);
		
	}
	
	@GetMapping("/gettourist/{id}")
	public ResponseEntity<?> getTouristInfo(@PathVariable("id")Integer id)
	{
		
			Tourist tourist = service.fetchTouristById(id);
			return new ResponseEntity<>(tourist, HttpStatus.OK);
		
	}
	@PutMapping("/updatetourist")
	public ResponseEntity<?> updateTouristInfo(@RequestBody Tourist tourist)
	{
		
			String status=service.updateTouristData(tourist);
			return new ResponseEntity<>(status, HttpStatus.OK);
		
	}
	
	@PatchMapping("/updateinfo/{id}/{budget}")
	public ResponseEntity<?> updateTouristInfo(@PathVariable("id")Integer id, 
			@PathVariable("budget")Double budget)
	{
		
			String status=service.updateTouristDataById(id, budget);
			return new ResponseEntity<>(status, HttpStatus.OK);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteTouristById(@PathVariable("id")Integer id)
	{
		
			String status=service.deleteTouristbyId(id);
			return new ResponseEntity<>(status, HttpStatus.OK);
		
	}

}
