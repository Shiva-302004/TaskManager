package com.gevernova.taskmanager.globalexception;

public class PriorityNotFoundException extends RuntimeException{
    public PriorityNotFoundException(String message){
        super(message);
    }
}
