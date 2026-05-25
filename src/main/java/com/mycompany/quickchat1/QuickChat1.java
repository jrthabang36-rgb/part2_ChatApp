package com.mycompany.quickchat1;

import java.util.Scanner;

public class QuickChat1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

System.out.println("===== REGISTER =====");

System.out.print("Enter username: ");
String username = input.nextLine();

System.out.print("Enter password: ");
String password = input.nextLine();

System.out.print("Enter cell number (+27): ");
String cell = input.nextLine();

// CREATE LOGIN OBJECT
Login login = new Login(username,
                        password,
                        cell);

// DISPLAY REGISTER MESSAGE
System.out.println(login.registerUser());

// STOP IF DETAILS INVALID
if(!login.checkUserName()
        || !login.checkPasswordComplexity()
        || !login.checkCellPhoneNumber()) {

    return;
}

// LOGIN SECTION
System.out.println("\n===== LOGIN =====");

System.out.print("Enter username: ");
String loginUsername = input.nextLine();

System.out.print("Enter password: ");
String loginPassword = input.nextLine();

// LOGIN CHECK
boolean loginSuccess =
        login.loginUser(loginUsername,
                        loginPassword);

// DISPLAY LOGIN STATUS
System.out.println(
        login.returnLoginStatus(loginSuccess)
);

// STOP IF LOGIN FAILS
if(!loginSuccess) {

    return;
}
        
        System.out.println("Welcome to QuickChat");

        while(true) {

            System.out.println("""
                    
                    Choose an option:
                    1. Send Messages
                    2. Show recently sent messages
                    3. Quit
                    """);

            int menuChoice = input.nextInt();
            input.nextLine();

            // OPTION 1
            if(menuChoice == 1) {

                System.out.print("How many messages do you want to send? ");

                int totalMessages = input.nextInt();
                input.nextLine();

                for(int i = 1; i <= totalMessages; i++) {

                    System.out.println("\nMessage " + i);

                    // RECIPIENT
                    System.out.print("Enter recipient number: ");
                    String recipient = input.nextLine();

                    // MESSAGE
                    System.out.print("Enter message: ");
                    String messageText = input.nextLine();

                    // CREATE OBJECT
                    Message msg =
                            new Message(i, recipient, messageText);

                    // VALIDATION
                    System.out.println(msg.checkRecipientCell());

                    System.out.println(msg.checkMessageLength());

                    // CHECK MESSAGE LENGTH
                    if(messageText.length() > 250) {

                        continue;
                    }

                    // DISPLAY HASH
                    System.out.println("Message Hash: "
                            + msg.getMessageHash());

                    // SEND OPTIONS
                    System.out.println("""
                            
                            Choose:
                            1. Send Message
                            2. Store Message
                            3. Disregard Message
                            """);

                    int option = input.nextInt();
                    input.nextLine();

                    System.out.println(msg.SentMessage(option));
                }

                // PRINT MESSAGES
                System.out.println(Message.printMessages());

                // TOTAL
                System.out.println("Total messages sent: "
                        + Message.returnTotalMessages());
            }

            // OPTION 2
            else if(menuChoice == 2) {

                System.out.println("Coming Soon.");
            }

            // OPTION 3
            else if(menuChoice == 3) {

                System.out.println("Goodbye.");
                break;
            }

            else {

                System.out.println("Invalid option.");
            }
        }
    }
}