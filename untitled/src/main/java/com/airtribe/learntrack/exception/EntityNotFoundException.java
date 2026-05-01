package com.airtribe.learntrack.exception;

public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(String entityName, Object fieldValue) {
        super(entityName + " not found with id : " + fieldValue);
    }
}