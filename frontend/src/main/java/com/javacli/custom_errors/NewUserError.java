package com.javacli.custom_errors;

public class NewUserError extends Exception {
    public NewUserError() {
        super();
    }

    public void printError(String message) {
        System.out.println(String.format("""
                ###########################################
                    SIGN UP ERROR: \n%s"

                ###########################################
                    """, message));
    }
}
