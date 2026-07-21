package com.skillio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skillio.exception.NotFoundException;
import com.skillio.model.Match;
import com.skillio.model.Team;
import com.skillio.repository.MatchRepository;
import com.skillio.repository.TeamRepository;

@Service
public class MatchService {
@Autowired
private MatchRepository mr;
@Autowired
private TeamRepository tr;


public Match getById(Long id) {
	Optional<Match>mt=mr.findById(id);
	if (mt.isPresent()) {
		Match mc=mt.get();
		return mr.save(mc);
	} else {
      throw new NotFoundException("Match Not Found");
	}
}


public List<Match> allMatchs() {
	List<Match>md=mr.findAll();
	if (md.isEmpty()) {
		throw new NotFoundException("There are no matches");
	}
	return md;
}


public Match addMatch(Match mt) {
	if(mt.getTeam1()!=null) {
		Long team1=mt.getTeam1().getId();
		Optional<Team>tt=tr.findById(team1);
		if (tt.isPresent()) {
			Team td=tt.get();
			mt.setTeam1(td);
		} else {
           throw new NotFoundException("Team1 Not Found");
		}
	}
		if(mt.getTeam2()!=null) {
			Long team2=mt.getTeam2().getId();
			Optional<Team>tp=tr.findById(team2);
			if(tp.isPresent()) {
				Team ts=tp.get();
				mt.setTeam2(ts);
			}else {
				throw new NotFoundException("Team2 Not Found");
			}
		}
	    
	return mr.save(mt);
}


public Match updateMatch(Long id, Match mt) {
	Optional<Match> md=mr.findById(id);
	if(md.isPresent()) {
		Match add=md.get();
		add.setMatchDate(mt.getMatchDate());
		add.setResult(mt.getResult());
		add.setVenue(null);
		
		if(mt.getTeam1()!=null) {
			Long teamId=mt.getTeam1().getId();
			Optional<Team>tt=tr.findById(teamId);
			if (tt.isPresent()) {
				Team ts=tt.get();
				mt.setTeam1(ts);
			} else {
              throw new NotFoundException("Team Not Found");
			}
		}
		if(mt.getTeam2()!=null) {
			Long teamId=mt.getTeam2().getId();
			Optional<Team>td=tr.findById(teamId);
			if (td.isPresent()) {
				Team tp=td.get();
				mt.setTeam1(tp);
			} else {
              throw new NotFoundException("Team Not Found");
			}
	   }

}
	return mr.save(mt);
}


public String removeMatch(Long id) {
	Optional<Match>mt=mr.findById(id);
	if (mt.isPresent()) {
		Match md=mt.get();
		
		mr.delete(md);
		return "Delete Sucessfully";
	} else {
       return "Match Not Found";
	}
}
}
