package com.skillio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skillio.exception.NotFoundException;
import com.skillio.model.Team;
import com.skillio.repository.TeamRepository;

@Service
public class TeamService {
	
@Autowired
private TeamRepository tr;

public Team getByName(String teamname) {
	Optional<Team>tm=tr.findByTeamName(teamname);
	if (tm.isPresent()) {
	return tm.get();
		
	} else {
     throw new NotFoundException("Team Not Found");
	}
}

public Team addTeam(Team tm) {
	Team ts=tr.save(tm);
	return ts;
}

public Team changeDetails(Long id, Team tm) {
	Optional<Team>tt=tr.findById(id);
	if (tt.isPresent()) {
		Team add=tt.get();
		add.setTeamName(tm.getTeamName());
		add.setCoachName(tm.getCoachName());
		add.setHomeGround(tm.getHomeGround());
		
		return tr.save(add);
	}else {
		throw new NotFoundException("Team Not Found");
	}
	
}

public String removeTeam(String teamname) {
	Optional<Team>tm=tr.findByTeamName(teamname);
	if(tm.isPresent()) {
		Team team=tm.get();
		tr.delete(team);
		return " delete Successfully";
	}
	return "Team Not Found";
}

public Team getById(Long id) {
	Optional<Team>td=tr.findById(id);
	if (td.isPresent()) {
		return td.get();
	} else {
     throw new NotFoundException("Team Not Found");
	}

}

public List<Team> getAllTeam() {
	List<Team>ts=tr.findAll();
	if(ts.isEmpty()) {
		throw new NotFoundException("there are no teams.");
	}
	return ts;
}


}
