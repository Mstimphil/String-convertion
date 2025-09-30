package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        String stringNumber = "111";
        System.out.println(stringNumber + 1);

        int parsedNumber = Integer.parseInt(stringNumber);

        int result = parsedNumber + 1;
        System.out.println(result);
    }
}
