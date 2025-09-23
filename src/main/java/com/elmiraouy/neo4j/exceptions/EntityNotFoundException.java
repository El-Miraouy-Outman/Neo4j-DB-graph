package com.elmiraouy.neo4j.exceptions;

import org.neo4j.driver.exceptions.Neo4jException;

public class EntityNotFoundException extends Neo4jException {
    public EntityNotFoundException(String message) {
        super(message);
    }
}
