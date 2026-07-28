
// Team  Operations  Section //

async function registerTeam() {
    
 const teamName= document.getElementById("teamname").value;
 const coachName= document.getElementById("coachname").value;
 const homeGround= document.getElementById("homeground").value;

 const user={teamName,coachName,homeGround};

 const api='http://localhost:8080/addteam';

const result=await fetch(api,{
    method:"post",
    headers:{
        "Content-Type":"application/json"
    },
    body:JSON.stringify(user)
 });

 const data= await result.json();

 document.getElementById("registerTeam").innerHTML="Team Added Successfully  "+"Team ID = "+data.id;
 
}
async function getTeam() {
    let teamName=document.getElementById("name").value;

    let api= 'http://localhost:8080/tname?tn='+teamName;

    result=await fetch(api,{
        method:"Get"
    });

    let finalResult=await result.json();
    document.getElementById("getTeam").innerHTML="Team Name = "+finalResult.teamName+"<br>"+
                                                "Coach Name = "+finalResult.coachName+"<br>"+
                                                "HomeGround Name =  "+finalResult.homeGround;
} 

async function updateTeam(){
    let id=document.getElementById("tid").value;

    let user={
           
       teamName: document.getElementById("tname").value,
       coachName: document.getElementById("cname").value,
       homeGround: document.getElementById("ground").value,
    };
     
    let api= 'http://localhost:8080/upteam?upt='+id;

    let result= await fetch(api,{
        method:"put",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify(user)
    });
    let data=await result.json();
    document.getElementById("updateTeam").innerHTML=" Team Updated Successfully "+"<br>"+
                                                      "Team Id = "+ data.id +"<br>"+
                                                     "Team Name = "+ data.teamName +"<br>"+
                                                     "Coach Name = "+ data.coachName +"<br>"+
                                                     "HomeGround Name = "+ data.homeGround;
}
async function deleteTeam() {
   let teamName=document.getElementById("tename").value;

   let api= 'http://localhost:8080/removet?ret='+teamName;

   let result= await fetch(api,{
    method:'delete'
   });
   
   let message=await result.text();

   document.getElementById("deleteTeam").innerHTML=message;

}

// Player Operation Section  //

async function registerPlayer() {
 const playerName= document.getElementById("playername").value;
 const age = document.getElementById("playerage").value;
 const role = document.getElementById("playerrole").value;
 const runsScored= document.getElementById("playerrun").value;
 const wicketsTaken= document.getElementById("playerwicket").value;
 const teamid= document.getElementById("teamid").value;

 const player={playerName,age,role,runsScored,wicketsTaken,
    team:{
    id:teamid
 }

 };

const api='http://localhost:8080/addplayer';

Result=await fetch(api,{
    method:'post',
    headers:{
        "Content-Type":"application/json"
    },
    body:JSON.stringify(player)
});

const finalResult=await Result.json();

document.getElementById("registerPlayer").innerHTML=" Player Added Successfully "+ "Player ID = " +finalResult.id;
}

async function getPlayer() {
    let id= document.getElementById("playerid").value;

    let api='http://localhost:8080/player?pd='+id;

    let Result= await fetch(api,{
        method:'Get'
    });
    
    let finalResult=await Result.json();

    document.getElementById("getPlayer").innerHTML="Player Name = "+finalResult.playerName+"<br>"+
                                                   "Age = "+finalResult.age+"<br>"+
                                                   "Role = "+finalResult.role+"<br>"+
                                                   "Runs = "+finalResult.runsScored+"<br>"+
                                                   "Team = "+finalResult.team.teamName;
}

async function updatePlayer() {
     let id= document.getElementById("pid").value;
    
     let user={
        playerName : document.getElementById("pname").value,
        age : document.getElementById("page").value,
        role : document.getElementById("prole").value,
        runsScored : document.getElementById("prun").value,
        wicketsTaken : document.getElementById("pwicket").value,
         team:{
            id:document.getElementById("tid").value,
         }
     };

     let api='http://localhost:8080/updateplayers?upp='+id;

     let Result=await fetch(api,{
        method:'put',
        headers:{
            "Content-Type":"application/json" 
         },
         body:JSON.stringify(user)
     });

     let data=await Result.json();

     document.getElementById("updatePlayer").innerHTML="Player Updated Successfully"+"<br>"+
                                              "Player Name = "+data.playerName+"<br>"+
                                                   "Age = "+data.age+"<br>"+
                                                   "Role = "+data.role+"<br>"+
                                                   "Runs = "+data.runsScored+"<br>"+
                                                   "Wicket = "+data.wicketsTaken+"<br>"+
                                                   "Team = "+data.team.teamName;
}
async function deletePlayer() {
    
     let id= document.getElementById("id").value;

     let api='http://localhost:8080/removep?rep='+id;

     Result=await fetch(api,{
        method:'delete'
     });
     
     let message=await Result.text();

     document.getElementById("deletePlayer").innerHTML=message;
}


// Match Operation Section  //

async function registerMatch() {
 const teamx= document.getElementById("team1id").value;
 const teamy= document.getElementById("team2id").value;
 const matchDate= document.getElementById("matchdate").value;
 const venue= document.getElementById("matchvenue").value;
 const result= document.getElementById("matchresult").value;

 const user={team1:{id:teamx}, team2:{id:teamy}, matchDate,venue,result};
 
 const api='http://localhost:8080/addmatch';

 const Result=await fetch(api,{
    method:'post',
    headers:{
        "Content-Type":"application/json"
    },
    body:JSON.stringify(user)

});
const data=await Result.json();

document.getElementById("registerMatch").innerHTML=" Match Added Successfully "+" Match ID = "+data.id;
}

async function getMatch() {

let id=document.getElementById("mid").value;

let api='http://localhost:8080/match?ma='+id;

let Result=await fetch(api,{
    method:'get'
});
let data=await Result.json();

document.getElementById("getMatch").innerHTML="Match Number = "+data.id+"<br>"+
                                            "Team1 Name = "+data.team1.teamName+"<br>"+
                                            "Team2 Name = "+data.team2.teamName+"<br>"+
                                            "Match Date = "+data.matchDate+"<br>"+
                                            "Venue = "+data.venue+"<br>"+
                                            "Result = "+data.result;
}

async function updateMatch() {

 let id=document.getElementById("matchid").value;

 let teamx= document.getElementById("t1id").value;
 let teamy= document.getElementById("t2id").value;
 let matchDate= document.getElementById("mdate").value;
 let venue= document.getElementById("mvenue").value;
 let result= document.getElementById("mresult").value;

 let user={id,team1:{id:teamx},team2:{id:teamy},matchDate,venue,result};

 let api='http://localhost:8080/updatematch?um='+id;

 let Result=await fetch(api,{
    method:'put',
    headers:{
        "Content-Type":"application/json"
    },
    body:JSON.stringify(user)
 });

 let data=await Result.json();
  document.getElementById("updateMatch").innerHTML="MatchDetails Are Updated Successfully "+"<br>"+
                                            "Match Number = "+data.id+"<br>"+
                                            "Team1 Name = "+data.team1.teamName+"<br>"+
                                            "Team2 Name = "+data.team2.teamName+"<br>"+
                                            "Match Date = "+data.matchDate+"<br>"+
                                            "Venue = "+data.venue+"<br>"+
                                            "Result = "+data.result;
}
async function deleteMatch() {
    let id=document.getElementById("id").value;

    let api='http://localhost:8080/removem?rem='+id;

    let Result=await fetch(api,{
        method:'delete'
    });

    let message=await Result.text();
    document.getElementById("deleteMatch").innerHTML=message;
}