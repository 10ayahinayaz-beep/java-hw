package ru.portal.service;

public class ContentNotFound extends RuntimeException {
    public ContentNotFound(String kind, long id) {
        super("Материал " + kind + "/" + id + " не найден");
    }
}
