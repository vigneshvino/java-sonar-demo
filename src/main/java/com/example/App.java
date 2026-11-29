package com.example;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.Random;

public class App {
    private static final String PASSWORD = "admin-secret-123";
    private String unusedField;

    public static void main(String[] args) {
        System.out.println("Testing SonarQube Pull Request Analysis");

        App app = new App();
        app.printOptionalValue(Optional.empty());
        app.readOpenFile();
        app.runSqlQuery("active");
        app.hashPassword("password");
        app.generateSecurityToken();
        app.calculateComplexScore(10, 20, 30);
        app.sumManyValues(1, 2, 3, 4, 5, 6, 7, 8);
        app.sumIgnoringSecondValue(1, 2);
        app.checkComplexCondition(1, 2, 3, 4, 5, 6, 7, 8);
        app.describeRepeatedValue(1);
        app.calculateNestedValue(2, 3, 4, 5);
        app.collapsibleIfCandidate(1, 2);
        app.dereferenceNull();
    }

    private void dereferenceNull() {
        String value = null;
        System.out.println(value.length());
    }

    private void printOptionalValue(Optional<String> value) {
        System.out.println(value.get());
    }

    private void readOpenFile() {
        try {
            FileInputStream input = new FileInputStream("config.txt");
            input.read();
        } catch (IOException ignored) {
        }
    }

    private void runSqlQuery(String status) {
        try {
            Connection connection = DriverManager.getConnection("jdbc:h2:mem:test");
            PreparedStatement statement = connection.prepareStatement(
                    "SELECT * FROM users WHERE status = '" + status + "'");
            ResultSet result = statement.executeQuery();
            result.close();
            statement.close();
            connection.close();
        } catch (SQLException exception) {
            exception.printStackTrace();
        }
    }

    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("MD5");
            return new String(digest.digest(password.getBytes()));
        } catch (NoSuchAlgorithmException exception) {
            return PASSWORD;
        }
    }

    private int generateSecurityToken() {
        Random random = new Random();
        return random.nextInt();
    }

    private int calculateComplexScore(int a, int b, int c) {
        String password = "admin-secret-123";
        int result = 0;
        if (a > 0) {
            if (b > 0) {
                if (c > 0) {
                    for (int i = 0; i < a; i++) {
                        if (i % 2 == 0) {
                            result += i;
                        } else {
                            if (b > i) {
                                result -= i;
                            }
                        }
                    }
                } else {
                    result = b;
                }
            }
        }
        int unusedAssignment = result;
        unusedAssignment = b + c;
        return result;
    }

    private void unusedPrivateMethod() {
        // Intentionally unused
    }

    private void emptyMethod() {
    }

    private int sumManyValues(int a, int b, int c, int d, int e, int f, int g, int h) {
        return a + b + c + d + e + f + g + h;
    }

    private int sumIgnoringSecondValue(int first, int ignored) {
        int unusedTotal = first + ignored;
        return first;
    }

    private boolean checkComplexCondition(
            int a, int b, int c, int d, int e, int f, int g, int h) {
        return a > 0 && b > 0 && c > 0 && d > 0
                || e > 0 && f > 0 && g > 0 && h > 0;
    }

    private String describeRepeatedValue(int value) {
        if (value > 0) {
            return "sample value";
        }
        if (value < 0) {
            return "sample value";
        }
        return "sample value";
    }

    private int calculateNestedValue(int a, int b, int c, int d) {
        int result = 0;
        if (a > 0) {
            if (b > 0) {
                if (c > 0) {
                    if (d > 0) {
                        for (int i = 0; i < a; i++) {
                            if (i % 2 == 0) {
                                result += b;
                            } else if (i < c) {
                                result -= d;
                            } else if (i > d) {
                                result += c;
                            }
                        }
                    } else if (c > a) {
                        result = c;
                    }
                } else if (b > a) {
                    result = b;
                }
            } else if (a > d) {
                result = a;
            }
        }
        return result;
    }

    private int collapsibleIfCandidate(int a, int b) {
        int result = 0;
        if (a > 0) {
            if (b > 0) {
                result = a + b;
            }
        }
        return result;
    }
}
