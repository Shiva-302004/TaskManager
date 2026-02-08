package com.gevernova.taskmanager.entity;

/**
 * Enum representing the current status of a task.
 */
public enum TaskStatus {

    /** Task has been created but not started yet */
    PENDING,

    /** Task is currently being worked on */
    IN_PROGRESS,

    /** Task has been completed */
    DONE
}
