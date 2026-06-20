package com.srgec.movies_app.config.exception;

public class UserNotFoundException extends Exception {
  public UserNotFoundException(){
    super("User not found");
  }

}
