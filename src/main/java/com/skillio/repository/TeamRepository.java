package com.skillio.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import com.skillio.model.Team;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long>{

	 Optional< Team> findByTeamName(String teamname);
}
