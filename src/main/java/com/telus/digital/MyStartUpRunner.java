package com.telus.digital;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class MyStartUpRunner implements CommandLineRunner {
    public void run(String... args) {
        System.out.println("App started with args: " + Arrays.toString(args));
    }
}