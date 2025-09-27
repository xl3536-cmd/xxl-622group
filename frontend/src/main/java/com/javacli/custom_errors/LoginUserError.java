package com.javacli.custom_errors;

public class LoginUserError extends Exception {
    public LoginUserError() {
        super();
    }

    public void printError(String message) {
        System.out.println(String.format("""
                ###########################################
                    LOGIN ERROR: \n%s"

                ###########################################
                    """, message));
    }

}
