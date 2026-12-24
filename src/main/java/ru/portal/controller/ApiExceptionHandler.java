package ru.portal.controller;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import ru.portal.service.ContentNotFound;
import ru.portal.service.InvalidContent;

@RestControllerAdvice
public class ApiExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);

    public record ApiError(int status, String message, List<String> details) {}

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ApiError> validation(MethodArgumentNotValidException ex) {
        var fields = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + " - " + e.getDefaultMessage())
                .toList();
        return ResponseEntity.badRequest().body(new ApiError(400, "Некорректный запрос", fields));
    }

    @ExceptionHandler(ContentNotFound.class)
    ResponseEntity<ApiError> missing(ContentNotFound ex) {
        return error(404, ex.getMessage());
    }

    @ExceptionHandler(InvalidContent.class)
    ResponseEntity<ApiError> invalid(InvalidContent ex) {
        return error(400, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    ResponseEntity<ApiError> invalidId() {
        return error(400, "Неверный id");
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<ApiError> other(Exception ex) {
        if (ex instanceof ErrorResponse response) {
            return error(response.getStatusCode().value(), response.getBody().getTitle());
        }
        return error(500, "Внутренняя ошибка сервера");
    }

    private ResponseEntity<ApiError> error(int status, String message) {
        return ResponseEntity.status(status).body(new ApiError(status, message, List.of()));
    }
}
