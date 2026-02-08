package com.gevernova.taskmanager.globalexception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> userNotFound(){
        return new ResponseEntity<>("user not found", HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<String> categoryNotFound(){
        return new ResponseEntity<>("category not found", HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(PriorityNotFoundException.class)
    public ResponseEntity<String> priorityNotFound(){
        return new ResponseEntity<>("category not found", HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<String> taskNotFound(){
        return new ResponseEntity<>("task not found", HttpStatus.NOT_FOUND);
    }
}
