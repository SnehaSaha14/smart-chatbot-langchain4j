package com.substring;

import java.io.BufferedReader;
import java.io.Console;
import java.io.IOException;
import java.io.InputStreamReader;

public class App {
    public static void main(String[] args)  throws IOException {
        System.out.println("---------Welcome to AI chatbot---------");
        System.out.println("---------Let's get Started----");
        System.out.println("Press 'quite' to exit the chatbot:");
        System.out.println("");

        BufferedReader r = new BufferedReader(
                new InputStreamReader(System.in));

        while (true){
            String s = r.readLine();
            if (s.trim().equalsIgnoreCase("quite")){
                System.out.println("Exiting the chatbot....");
                break;
            }
            System.out.println("You entered: "+s);

        }
    }
    //1. English Subject is divided in 3 parts:
    //1. EXperminet ( the 5 units that we wrote)
    //2. attach before next assignment, rubrics need to be done
    //3.
}

