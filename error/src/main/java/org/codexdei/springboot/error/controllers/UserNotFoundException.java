package org.codexdei.springboot.error.controllers;

public class UserNotFoundException extends RuntimeException{

    public UserNotFoundException(String message){

        super(message);
    }

}
