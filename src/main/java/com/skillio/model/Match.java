package com.skillio.model;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity(name = "matches")
public class Match {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	  
	    @ManyToOne
	    @JoinColumn(name = "team1_id")
	    private Team team1;

	    @ManyToOne
	    @JoinColumn(name = "team2_id")
	    private Team team2;
        
	    private String matchDate; 
	    private String venue;
	    private String result;


}
