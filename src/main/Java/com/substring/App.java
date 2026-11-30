package com.substring;

import java.io.BufferedReader;
import java.io.Console;
import java.io.IOException;
import java.io.InputStreamReader;

public class App {
    public static void main(String[] args)  throws IOException {
        System.out.println("---------Welcome to chatbot-----------");
        System.out.println("---------Let's get Started----");
        System.out.print("Press 'quite' to exit the chatbot:");
        System.out.println();

        BufferedReader r = new BufferedReader(
                new InputStreamReader(System.in));

        while (true){
            String s = r.readLine();
            if (s.equals("quite")){
                break;
            }
            System.out.println("You entered: "+s);

        }
    }
}

