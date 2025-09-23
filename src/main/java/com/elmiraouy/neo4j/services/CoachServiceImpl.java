package com.elmiraouy.neo4j.services;

import com.elmiraouy.neo4j.entities.Coach;
import com.elmiraouy.neo4j.entities.Team;
import com.elmiraouy.neo4j.repositories.CoachRepository;
import com.elmiraouy.neo4j.repositories.TeamRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class CoachServiceImpl implements  CoachService{
    private final CoachRepository coachRepo;
    private final TeamRepository teamRepo;

    public CoachServiceImpl(CoachRepository coachRepo, TeamRepository teamRepo) {
        this.coachRepo = coachRepo;
        this.teamRepo = teamRepo;
    }

    // Version entités (lit coach & team, ajoute au Set, puis save)
    @Transactional
    public void linkCoachToTeam(String coachName, String teamName) {
        Coach coach = coachRepo.findByName(coachName)
                .orElseThrow(() -> new IllegalArgumentException("Coach introuvable: " + coachName));
        Team team = teamRepo.findByName(teamName)
                .orElseThrow(() -> new IllegalArgumentException("Team introuvable: " + teamName));

        if (coach.getCoachesFor() == null) {
            coach.setCoachesFor(new java.util.HashSet<>());
        }
        boolean alreadyLinked = coach.getCoachesFor().stream()
                .anyMatch(t -> teamName.equals(t.getName()));
        if (!alreadyLinked) {
            coach.getCoachesFor().add(team);
            coachRepo.save(coach); // equiv  (:COACH)-[:COACHES_FOR]->(:TEAM)
        }
    }

    @Transactional
    public void unlinkCoachFromTeam(String coachId, String teamId) {
        Coach coach = coachRepo.findById(coachId)
                .orElseThrow(() -> new IllegalArgumentException("Coach introuvable: " + coachId));
        if (coach.getCoachesFor() != null) {
            coach.getCoachesFor().removeIf(t -> teamId.equals(t.getId()));
            coachRepo.save(coach); // supprime la relation
        }
    }
    // sans charge le graph
    @Transactional
    public void linkCoachToTeamFast(String coachName, String teamName) {
        //  vérifier l'existence avant (sinon MERGE échoue silencieusement si l'un manque)
        if (coachRepo.findByName(coachName).isEmpty()){
            throw new IllegalArgumentException("Coach introuvable: " + coachName);
        }
        if (teamRepo.findByName(teamName).isEmpty()) {
            throw new IllegalArgumentException("Team introuvable: " + teamName);
        }
        coachRepo.linkCoachToTeam(coachName, teamName);
    }

    @Transactional
    public void unlinkCoachFromTeamFast(String coachId, String teamId) {
        coachRepo.unlinkCoachFromTeam(coachId, teamId);
    }
}
