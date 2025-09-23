package com.elmiraouy.neo4j.services;

public interface CoachService {
    public void unlinkCoachFromTeamFast(String coachId, String teamId) ;
    public void linkCoachToTeamFast(String coachName, String teamName) ;
    public void unlinkCoachFromTeam(String coachId, String teamId) ;
    public void linkCoachToTeam(String coachName, String teamName) ;
}
