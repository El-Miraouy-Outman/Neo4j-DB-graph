package com.elmiraouy.neo4j.repositories;

import com.elmiraouy.neo4j.entities.Coach;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;

import java.util.Optional;

public interface  CoachRepository extends Neo4jRepository<Coach,String> {
    // performante ( sans charger le graphe )
    @Query("""
    MATCH (c:COACH {id: $coachName}), (t:TEAM {id: $teamName})
    MERGE (c)-[:COACHES_FOR]->(t)
  """)
    void linkCoachToTeam(String coachName, String teamName);

    @Query("""
    MATCH (c:COACH {id: $coachId})-[r:COACHES_FOR]->(t:TEAM {id: $teamId})
    DELETE r
  """)
    void unlinkCoachFromTeam(String coachId, String teamId);
    Optional<Coach> findByName(String name);
}
