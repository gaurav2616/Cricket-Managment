package com.skillio.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.skillio.model.Player;
import com.skillio.model.Team;
import com.skillio.service.TeamService;

@RestController
@CrossOrigin("*")
public class TeamController {

	@Autowired
	private TeamService ts;
	
	@GetMapping("/tname")
	public ResponseEntity<Team> getByName(@RequestParam("tn")String teamname) {
		Team td=ts.getByName(teamname);
		return ResponseEntity.ok(td);
		
	}
	@GetMapping("/tid{ti}")
	public ResponseEntity<Team> getById(@PathVariable("ti")Long id) {
		Team td= ts.getById( id);
		return ResponseEntity.ok(td);
	}
	@PostMapping("/addteam")
	public Team addTeam(@RequestBody Team tm) {
		return ts.addTeam(tm);
		
	}
	@PutMapping("/upteam")
	public ResponseEntity<Team> changeDetails(@RequestParam("upt") Long id, @RequestBody Team tm) {
		Team td= ts.changeDetails(id, tm);
		return ResponseEntity.ok(td);
	}
	@DeleteMapping("/removet")
	public String removeTeam(@RequestParam("ret") String teamname) {
		return ts.removeTeam(teamname);
	}
	@GetMapping("/allteam")
	public ResponseEntity <List<Team>>getAllTeam(){
		List<Team>td=ts.getAllTeam();
		return ResponseEntity.ok(td);
	}
	
}
