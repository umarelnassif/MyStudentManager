package com.myfirst.StudentManager.Exception;


public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException (Long id) {
        super("Student Not Found with Id" +id);
    }
}