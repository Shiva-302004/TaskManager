package com.gevernova.taskmanager.globalexception;

public class TaskNotFoundException extends RuntimeException{
    public TaskNotFoundException(String mes){
        super(mes);
    }
}
