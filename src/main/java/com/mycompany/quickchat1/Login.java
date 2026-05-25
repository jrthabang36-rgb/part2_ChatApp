package com.mycompany.quickchat1;

public class Login {

    // VARIABLES
    private String username;
    private String password;
    private String cellPhoneNumber;

    // CONSTRUCTOR
    public Login(String username,
                 String password,
                 String cellPhoneNumber) {

        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    // CHECK USERNAME
    public boolean checkUserName() {

        return username.contains("_")
                && username.length() <= 5;
    }

    // CHECK PASSWORD
    public boolean checkPasswordComplexity() {

        return password.length() >= 8
                && password.matches(".*[A-Z].*")
                && password.matches(".*[0-9].*")
                && password.matches(".*[!@#$%^&*()].*");
    }

    // CHECK CELL NUMBER
    public boolean checkCellPhoneNumber() {

        return cellPhoneNumber.matches("^\\+27\\d{9}$");
    }

    // REGISTER USER
    public String registerUser() {

        if(!checkUserName()) {

            return """
                   Username is not correctly formatted;
                   please ensure that your username contains
                   an underscore and is no more than five
                   characters in length.
                   """;
        }

        if(!checkPasswordComplexity()) {

            return """
                   Password is not correctly formatted;
                   please ensure that the password contains
                   at least eight characters, a capital letter,
                   a number, and a special character.
                   """;
        }

        if(!checkCellPhoneNumber()) {

            return """
                   Cell phone number incorrectly formatted
                   or does not contain international code.
                   """;
        }

        return "User has been registered successfully.";
    }

    // LOGIN USER
    public boolean loginUser(String enteredUsername,
                             String enteredPassword) {

        return enteredUsername.equals(username)
                && enteredPassword.equals(password);
    }

    // LOGIN STATUS
    public String returnLoginStatus(boolean loginSuccess) {

        if(loginSuccess) {

            return "Welcome " + username
                    + " it is great to see you again.";
        }

        return "Username or password incorrect, please try again.";
    }
}
