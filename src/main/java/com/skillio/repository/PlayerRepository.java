package com.skillio.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillio.model.Player;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
   List< Player> findByplayerName(String playername);
   
	
}
