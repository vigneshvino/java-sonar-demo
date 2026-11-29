package com.example;

import java.io.IOException;
import java.util.Optional;

public class Demo3 {

    public static void main(String[] args) {
        System.out.println("Testing SonarQube Pull Request Analysis");
        String password = "admin-secret-123";
        Demo3 demo = new Demo3();
        demo.runSonarSmellDemo(password);
    }

    public void runSonarSmellDemo(String password) {
        String databasePassword = "hardcoded-database-password";
        String value = null;
        Optional<String> optionalValue = Optional.empty();

        if (password != null) {
            if (password.length() > 5) {
                System.out.println(optionalValue.get());
            }
        }

        if (value != null) {
            System.out.println(value.length());
        } else {
            System.out.println(value.length());
        }

        int unusedValue = 10;
        unusedValue = 20;
        unusedValue = 30;

        try {
            throw new IOException("demo");
        } catch (IOException exception) {
        }

        unusedPrivateMethod();
    }

    private void unusedPrivateMethod() {
    }
}
