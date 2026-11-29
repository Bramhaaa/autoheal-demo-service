package com.autoheal.demo.eval;

public class EmailAddressValidator {

  public boolean isValid(String email) {
    if (email == null || email.isBlank()) {
      return false;
    }
    return email.contains("@");
  }
}
