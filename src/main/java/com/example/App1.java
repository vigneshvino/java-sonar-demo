package com.example;

public class App1 {
    private int unusedCounter;



    public static void main(String[] args) {
        System.out.println("Testing SonarQube Pull Request Analysis");
        String password = "admin-secret-123";
        String password1 = "admin-secret-435";

        App1 app = new App1();
        app.printRepeatedMessages(1);
        app.sumValues(1, 2, 3, 4, 5, 6, 7, 8);
        app.calculateBranchScore(4, 3, 2, 1);
    }

    private void printRepeatedMessages(int count) {
        for (int i = 0; i < count; i++) {
            System.out.println("sample message");
            System.out.println("sample message");
            System.out.println("sample message");
        }
    }

    private int sumValues(int a, int b, int c, int d, int e, int f, int g, int h) {
        int unusedTotal = a + b;
        int overwrittenValue = a;
        overwrittenValue = b;
        int result = a + b + c + d + e + f + g + h;
        return result;
    }

    private int calculateBranchScore(int a, int b, int c, int d) {
        int score = 0;
        if (a > 0) {
            if (b > 0) {
                if (c > 0) {
                    if (d > 0) {
                        for (int i = 0; i < a; i++) {
                            if (i % 2 == 0 && b > i) {
                                score += c;
                            } else if (i < d || c > i) {
                                if (a > i && b != c) {
                                    score -= d;
                                }
                            }
                        }
                    } else if (c > a && b > d) {
                        score = c;
                    }
                } else if (b > a && d > 0) {
                    score = b;
                }
            } else if (a > d && c > 0) {
                score = a;
            }
        }
        return score;
    }

    private void testSonarDetection() {
        String value = null;
        System.out.println(value.length());
    }

    private void testUnusedVariables() {
        int definitelyUnused = 123;
        String unusedString = "This variable is never used";
    }

    public void processCustomerData(String customerName, int age, boolean active) {

        String result = "";
        String unusedVariable = "Not used";
        int temporaryValue = 10;

        temporaryValue = 20;
        temporaryValue = 30;

        if (active) {
            if (age > 18) {
                if (customerName != null) {
                    if (customerName.length() > 5) {
                        if (customerName.startsWith("A")) {
                            result = "Customer is eligible";
                        } else {
                            result = "Customer is eligible";
                        }
                    } else {
                        result = "Customer is eligible";
                    }
                } else {
                    result = "Customer is eligible";
                }
            } else {
                result = "Customer is eligible";
            }
        } else {
            result = "Customer is eligible";
        }

        if (result.equals("Customer is eligible")) {
            System.out.println("Customer is eligible");
        }

        if (result.equals("Customer is eligible")) {
            System.out.println("Customer is eligible");
        }

        System.out.println(result);
    }
}
