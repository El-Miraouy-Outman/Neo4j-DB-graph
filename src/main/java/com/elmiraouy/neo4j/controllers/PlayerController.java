package com.elmiraouy.neo4j.controllers;

import com.elmiraouy.neo4j.entities.Player;
import com.elmiraouy.neo4j.dtos.PlayerInput;
import com.elmiraouy.neo4j.exceptions.EntityNotFoundException;
import com.elmiraouy.neo4j.repositories.CoachRepository;
import com.elmiraouy.neo4j.services.CoachService;
import com.elmiraouy.neo4j.services.PlayerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    private final PlayerService service;
    private final CoachService coachService;

    public PlayerController(PlayerService service,CoachService coachService ) {

        this.service = service;
        this.coachService=coachService;
    }

    @PostMapping
    public ResponseEntity<Player> create(@RequestBody PlayerInput in) {
        Player created = service.create(in);
        return new ResponseEntity<>(created,HttpStatus.CREATED);
    }

    @GetMapping
    public List<Player> list() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Player get(@PathVariable String id) {
        return service.getById(id);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Player>> search(@RequestParam String name) {
        return  new ResponseEntity<>(service.searchByName(name), HttpStatus.OK);
    }
    @GetMapping("/byCoach")
    public ResponseEntity<List<Player>> playersByCoach(@RequestParam String name) {
        return  new ResponseEntity<>(service.playersByCoach( name), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public Player update(@PathVariable String id, @RequestBody PlayerInput in) {
        return service.update(id, in);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> delete(@PathVariable String id) {
        service.delete(id);
        return new ResponseEntity<>(service.delete(id),HttpStatus.OK);
    }

    // Coach --> Team
    @PutMapping("/linkCoachToTeam")
    public ResponseEntity<?> linkCoachToTeam(@RequestParam String coachName, @RequestParam String teamName) {
        try {
            coachService.linkCoachToTeamFast(coachName, teamName);
            return ResponseEntity.ok().body("Coach lié à l'équipe avec succès.");
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        } catch (Exception e) {
            System.out.println();
            return ResponseEntity.status(500).body("Erreur interne du serveur.");
        }
    }
}
