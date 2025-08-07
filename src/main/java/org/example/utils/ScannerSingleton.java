package org.example.utils;

import java.util.Scanner;

// Scanner with single ton behaviour
public class ScannerSingleton {
    private static final Scanner SCANNER = new Scanner(System.in);

    private ScannerSingleton() {
        // Private constructor to prevent instantiation
    }

    public static Scanner getInstance() {
        return SCANNER;
    }
}
