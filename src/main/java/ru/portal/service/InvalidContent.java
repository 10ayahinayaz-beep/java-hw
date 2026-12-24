package ru.portal.service;

public class InvalidContent extends RuntimeException {
    public InvalidContent(String message) {
        super(message);
    }
}
