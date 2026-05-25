package com.mycompany.quickchat1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    // MESSAGE LENGTH VALID
    @Test
    public void testMessageLengthSuccess() {

        Message msg =
                new Message(1,
                            "+27760247887",
                            "Hello");

        String result = msg.checkMessageLength();

        assertEquals("Message sent.", result);
    }

    // MESSAGE TOO LONG
    @Test
    public void testMessageLengthFail() {

        String longMessage =
                "a".repeat(251);

        Message msg =
                new Message(1,
                            "+27760247887",
                            longMessage);

        String result =
                msg.checkMessageLength();

        assertEquals(
                "Message exceeds 250 characters.",
                result
        );
    }

    // RECIPIENT VALID
    @Test
    public void testRecipientSuccess() {

        Message msg =
                new Message(1,
                            "+27760247887",
                            "Hi");

        String result =
                msg.checkRecipientCell();

        assertEquals(
                "Cell phone number successfully captured.",
                result
        );
    }

    // RECIPIENT INVALID
    @Test
    public void testRecipientFail() {

        Message msg =
                new Message(1,
                            "0760247887",
                            "Hi");

        String result =
                msg.checkRecipientCell();

        assertEquals(
                "Cell phone number is incorrectly formatted.",
                result
        );
    }

    // MESSAGE ID VALID
    @Test
    public void testMessageID() {

        Message msg =
                new Message(1,
                            "+27760247887",
                            "Hello");

        assertTrue(msg.checkMessageID());
    }

    // TOTAL MESSAGES
    @Test
    public void testTotalMessages() {

        Message msg1 =
                new Message(1,
                            "+27760247887",
                            "Hi");

        Message msg2 =
                new Message(2,
                            "+27760247887",
                            "Hello");

        msg1.SentMessage(1);
        msg2.SentMessage(1);

        assertEquals(
                2,
                Message.returnTotalMessages()
        );
    }
}