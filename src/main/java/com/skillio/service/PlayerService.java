package com.skillio.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skillio.exception.NotFoundException;
import com.skillio.model.Player;
import com.skillio.model.Team;
import com.skillio.repository.PlayerRepository;
import com.skillio.repository.TeamRepository;

@Service
public class PlayerService {
@Autowired
private PlayerRepository pr;

@Autowired
private TeamRepository tr;


public List<Player> getByName(String playername) {
	List<Player>pp=pr.findByplayerName(playername);
	if(pp.isEmpty()) {
		throw new NotFoundException("Player Not Found");
	}
	return pp;
}

public List<Player> allPlayer() {
	List<Player>pd=pr.findAll();
	if(pd.isEmpty()) {
		throw new NotFoundException("There are no players");
	}
	return pd;
}

public Player getById(Long id) {
	Optional<Player>pp=pr.findById(id);
	if (pp.isPresent()) {
		return pp.get();
	} else {
     throw new NotFoundException("Player Not Found");
	}

}

public Player addPlayer(Player pp) {
	if (pp.getTeam()!=null) {
		
		Long teamId=pp.getTeam().getId();
		Optional<Team>tt=tr.findById(teamId);
	 
		if(tt.isPresent()) {
			Team te=tt.get();
			pp.setTeam(te);
		}else {
		throw new NotFoundException("Team Not Found");
		}
		
	}
	return pr.save(pp);
   }

public Player updatePlayer(Long id, Player py) {
	Optional<Player>ps=pr.findById(id);
	if (ps.isPresent()) {
		Player add=ps.get();
		add.setAge(py.getAge());
		add.setPlayerName(py.getPlayerName());
		add.setRole(py.getRole());
		add.setRunsScored(py.getRunsScored());
		
		add.setWicketsTaken(py.getWicketsTaken());
	
		
		if(py.getTeam()!=null) {
			Long teamId=py.getTeam().getId();
			Optional<Team>ts=tr.findById(teamId);
			if(ts.isPresent()) {
				Team te=ts.get();
				add.setTeam(te);
			}else {
				throw new NotFoundException("Team Not Found");
			}
		}
		
		return pr.save(add);

	} else {
      throw new NotFoundException("Player Not Found");
	}
}

public String deletePlayer(Long id) {
	Optional<Player>ps=pr.findById(id);
	if (ps.isPresent()) {
		Player pt=ps.get();
		pr.delete(pt);
	return "Delete Successfully";	
	}else
	return "Player Not Found";
}



public Player transferPlayer(Long playerId, Long teamId) {
	Optional<Player>nt=pr.findById(playerId);
	if (nt.isPresent()) {
	
		Optional<Team>tn=tr.findById(teamId);
	    if (tn.isPresent()) {
			Player pf=nt.get();
			Team tf=tn.get();
			
			pf.setTeam(tf);
			
		  return  pr.save(pf);
	    }else {
		   
			throw new NotFoundException("Team Not Found");
		}
	    
	   
	} else {
        throw new NotFoundException("Player Not Found");
	}
	
}


}
