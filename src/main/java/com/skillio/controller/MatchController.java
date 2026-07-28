package com.skillio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.skillio.model.Match;
import com.skillio.repository.TeamRepository;
import com.skillio.service.MatchService;

@RestController
@CrossOrigin("*")
public class MatchController {
@Autowired
private MatchService ms;

@GetMapping("/match")
public ResponseEntity<Match> getById(@RequestParam("ma") Long id) {
	Match mt=ms.getById(id);

	return ResponseEntity.ok(mt);
}

@GetMapping("/matchs")
public ResponseEntity <List<Match>> allMatchs(){
	List<Match> md=ms.allMatchs();
	return ResponseEntity.ok(md);	
}

@PostMapping("/addmatch")
public ResponseEntity<Match> addMatch(@RequestBody Match mt) {
	Match md= ms.addMatch(mt);
	return ResponseEntity.ok(md);
}

@PutMapping("/updatematch")
public ResponseEntity<Match> updateMatch(@RequestParam("um")Long id, @RequestBody Match mt) {
	Match md= ms.updateMatch(id,mt);
	return ResponseEntity.ok(md);
}
@DeleteMapping("/removem")
public String removeMatch(@RequestParam("rem")Long id) {
	return ms.removeMatch(id);
	
}
}
