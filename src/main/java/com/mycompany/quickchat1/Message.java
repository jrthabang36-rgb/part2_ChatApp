package com.mycompany.quickchat1;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

public class Message {

    // VARIABLES
    private String messageID;
    private int messageNumber;
    private String recipient;
    private String message;
    private String messageHash;

    // ARRAYLIST
    private static ArrayList<Message> sentMessages =
            new ArrayList<>();

    // CONSTRUCTOR
    public Message(int messageNumber,
                   String recipient,
                   String message) {

        this.messageID = generateMessageID();
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.message = message;

        this.messageHash = createMessageHash();
    }

    // GENERATE MESSAGE ID
    private String generateMessageID() {

        Random random = new Random();

        long number =
                1000000000L +
                (long)(random.nextDouble() * 9000000000L);

        return String.valueOf(number);
    }

    // CHECK MESSAGE ID
    public boolean checkMessageID() {

        return messageID.length() <= 10;
    }

    // CHECK RECIPIENT NUMBER
    public String checkRecipientCell() {

        if(recipient.startsWith("+")
                && recipient.length() <= 12) {

            return "Cell phone number successfully captured.";

        } else {

            return "Cell phone number is incorrectly formatted.";
        }
    }

    // CHECK MESSAGE LENGTH
    public String checkMessageLength() {

        if(message.length() <= 250) {

            return "Message sent.";

        } else {

            return "Message exceeds 250 characters.";
        }
    }

    // CREATE HASH
    public String createMessageHash() {

        String[] words = message.split(" ");

       String firstWord = words[0];

String lastWord;

if(words.length > 1) {

    lastWord = words[words.length - 1];

} else {

    lastWord = "";
}

        String hash =
                messageID.substring(0, 2)
                + ":" + messageNumber
                + ":" + firstWord + " " + lastWord;

        return hash.toUpperCase();
    }

    // SEND MESSAGE
    public String SentMessage(int option) {

        switch(option) {

            case 1:

                sentMessages.add(this);

                return "Message successfully sent.";

            case 2:

                storeMessage();

                return "Message successfully stored.";

            case 3:

                return "Message disregarded.";

            default:

                return "Invalid option.";
        }
    }

    // STORE MESSAGE
    public void storeMessage() {

        try {

            FileWriter file =
                    new FileWriter("storedMessage.json");

            file.write("{\n");
            file.write("\"MessageID\":\""
                    + messageID + "\",\n");

            file.write("\"Recipient\":\""
                    + recipient + "\",\n");

            file.write("\"Message\":\""
                    + message + "\",\n");

            file.write("\"MessageHash\":\""
                    + messageHash + "\"\n");

            file.write("}");

            file.close();

        } catch(IOException e) {

            System.out.println("Error storing message.");
        }
    }

    // PRINT MESSAGES
    public static String printMessages() {

        String output = "";

        for(Message msg : sentMessages) {

            output += "\n-------------------";
            output += "\nMessage ID: "
                    + msg.messageID;

            output += "\nMessage Hash: "
                    + msg.messageHash;

            output += "\nRecipient: "
                    + msg.recipient;

            output += "\nMessage: "
                    + msg.message;

            output += "\n-------------------\n";
        }

        return output;
    }

    // TOTAL MESSAGES
    public static int returnTotalMessages() {

        return sentMessages.size();
    }

    // GETTERS
    public String getMessageID() {

        return messageID;
    }

    public String getMessageHash() {

        return messageHash;
    }

    public String getRecipient() {

        return recipient;
    }

    public String getMessage() {

        return message;
    }
}