package com.skillio.controller;

import java.util.List;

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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.skillio.model.Player;
import com.skillio.service.PlayerService;

@RestController
@CrossOrigin("*")
public class PlayerController {

@Autowired
private PlayerService ps;

@GetMapping("/pname/{pn}")
public ResponseEntity <List<Player>>getByName(@PathVariable("pn")String playername){
	List<Player>pd= ps.getByName(playername);
	return ResponseEntity.ok(pd);
	
	
}
@GetMapping("/players")
public ResponseEntity<List<Player>> allPlayer(){
	List<Player>pd=ps.allPlayer();
	return ResponseEntity.ok(pd);
	
}
@GetMapping("/player")
public ResponseEntity<Player> getById(@RequestParam("pd")Long id) {
      Player pd= ps.getById(id);
	return ResponseEntity.ok(pd);
	
}

@PostMapping("/addplayer")
public ResponseEntity<Player> addPlayer(@RequestBody Player pp) {
	Player pd= ps.addPlayer( pp);
	return ResponseEntity.ok(pd);
}


@PutMapping("/updateplayers")
public ResponseEntity<Player> updatePlayer(@RequestParam("upp")Long id , @RequestBody Player py) {
	Player pd= ps.updatePlayer(id, py);
	return ResponseEntity.ok(pd);
}


@DeleteMapping("/removep")
public String deletePlayer(@RequestParam("rep")Long id) {
	return ps.deletePlayer(id);
	
}
@PutMapping("/transfer/{playerId}/{teamId}")
public Player transferPlayer(@PathVariable Long playerId,
                             @PathVariable Long teamId) {

    return ps.transferPlayer(playerId, teamId);
}
}
