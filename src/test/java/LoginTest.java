package com.mycompany.quickchat1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    // USERNAME CORRECT
    @Test
    public void testUserNameCorrectlyFormatted() {

        Login login =
                new Login("kyl_1",
                          "Ch&&sec@ke99!",
                          "+27838968976");

        assertTrue(login.checkUserName());
    }

    // USERNAME INCORRECT
    @Test
    public void testUserNameIncorrectlyFormatted() {

        Login login =
                new Login("kyle!!!!!!",
                          "Ch&&sec@ke99!",
                          "+27838968976");

        assertFalse(login.checkUserName());
    }

    // PASSWORD CORRECT
    @Test
    public void testPasswordMeetsComplexity() {

        Login login =
                new Login("kyl_1",
                          "Ch&&sec@ke99!",
                          "+27838968976");

        assertTrue(login.checkPasswordComplexity());
    }

    // PASSWORD INCORRECT
    @Test
    public void testPasswordDoesNotMeetComplexity() {

        Login login =
                new Login("kyl_1",
                          "password",
                          "+27838968976");

        assertFalse(login.checkPasswordComplexity());
    }

    // CELL NUMBER CORRECT
    @Test
    public void testCellPhoneCorrectlyFormatted() {

        Login login =
                new Login("kyl_1",
                          "Ch&&sec@ke99!",
                          "+27838968976");

        assertTrue(login.checkCellPhoneNumber());
    }

    // CELL NUMBER INCORRECT
    @Test
    public void testCellPhoneIncorrectlyFormatted() {

        Login login =
                new Login("kyl_1",
                          "Ch&&sec@ke99!",
                          "08966553");

        assertFalse(login.checkCellPhoneNumber());
    }

    // LOGIN SUCCESS
    @Test
    public void testLoginSuccessful() {

        Login login =
                new Login("kyl_1",
                          "Ch&&sec@ke99!",
                          "+27838968976");

        boolean result =
                login.loginUser("kyl_1",
                                "Ch&&sec@ke99!");

        assertTrue(result);
    }

    // LOGIN FAILED
    @Test
    public void testLoginFailed() {

        Login login =
                new Login("kyl_1",
                          "Ch&&sec@ke99!",
                          "+27838968976");

        boolean result =
                login.loginUser("wrong",
                                "wrong");

        assertFalse(result);
    }
}