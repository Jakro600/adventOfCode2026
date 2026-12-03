package day2;

import java.io.BufferedReader;
import java.io.FileReader;

public class Day2 {
    public static void main(String[] args) {
        String fileName = "resources/day2/" + args[0];
        BufferedReader document;
        String program;

        Character[] waypoints = new Character[] {'r', 'o', 'y', 'g', 'b', 'v'};

        try {
            document = new BufferedReader(new FileReader(fileName));
            program = document.readLine();

            int distance = 0;
            int location = 0;

            for(int i = 0; i < program.length(); i++) {
                Character instruction = program.charAt(i);

                location++;
                if(location == waypoints.length) {
                    location = 0;
                }
                distance++;

                while(instruction != waypoints[location]) {
                    location++;
                    if(location == waypoints.length) {
                        location = 0;
                    }
                    distance++;
                }
            }

            System.out.println("Distance Traveled: " + distance);
        } catch(java.io.FileNotFoundException e) {
            System.out.println("Error Opening File");
            System.out.println(e.toString());
        } catch(java.io.IOException e) {
            System.out.println("Error Reading File");
            System.out.println(e.toString());
        }
    }
}