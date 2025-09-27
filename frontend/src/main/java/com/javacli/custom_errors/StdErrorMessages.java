package com.javacli.custom_errors;

public class StdErrorMessages {

    public final static void repromptLogin() {
        System.out.println("""
                    Would you like to try logging in?
                        1) Yes
                        2) No

                """);
    }

    public final static void incorrectInput() {
        System.out.println("""
                #############################################
                #   OOPS! Invalid input, please try again   #
                #############################################
                """);
    }

}
