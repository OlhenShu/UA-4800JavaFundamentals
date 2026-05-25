package com.softserve.academy.module12.pracTask;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserValidator {
    private static final String USERNAME = "^[a-zA-Z][a-zA-Z0-9_]{2,14}$";

    public static void main(String[] args) {
        String username2char = "a1";
        String username2 = "aasd1";
        String username15char = "adfDSdfSA1kS_Me";
        String username16char = "adfDSdfSA1kS_MeQ";
        String usernamespecial = "aasfS$";
        List<String> list = Arrays.asList(username2char, username2, username15char, username16char, usernamespecial);
        for (String str : list) {
            System.out.println(str + ": " + isValid(str));
        }

    }

    public static String isValid(String username) {
        Pattern pattern = Pattern.compile(USERNAME);

        Matcher matcher = pattern.matcher(username);
        if (!matcher.find()) {
            return "Username is invalid";
        }
        return "Username is valid";
    }

}
