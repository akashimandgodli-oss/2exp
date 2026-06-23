package org.example;

public class App {
    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        App app = new App();
        int result = app.add(3, 2);  // fixed here
        System.out.println("Running test 3+2=" + result);
        System.out.println("Application Executed Successfully");
    }
}
