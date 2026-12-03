package day1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String fileName = "resources/day1/" + args[0];
        BufferedReader document;
        String rawId;
        Integer id;

        HashMap<Integer, Integer> collectedIds = new HashMap<>();
        Integer[] solutionIds = new Integer[3];

        try {
            document = new BufferedReader(new FileReader(fileName));
            rawId = document.readLine();

            while(rawId != null) {
                id = Integer.parseInt(rawId);

                if(collectedIds.containsKey(id)) {
                    collectedIds.replace(id, collectedIds.get(id) + 1);
                } else {
                    collectedIds.put(id, 1);
                }

                rawId = document.readLine();
            }

            for(int i = 0; i < solutionIds.length; i++) {
                Integer commonIdKey = Collections.max(collectedIds.entrySet(), Map.Entry.comparingByValue()).getKey();
                solutionIds[i] = commonIdKey;
                collectedIds.remove(commonIdKey);
            }

            Integer solution = 0;
            for(Integer solutionId : solutionIds) {
                if(solution == 0) {
                    solution = solutionId;
                } else {
                    solution = solution * solutionId;
                }
            }

            System.out.println("The solution is: " + solution);
        } catch(java.io.FileNotFoundException e) {
            System.out.println("Error Opening File");
            System.out.println(e.toString());
        } catch(java.io.IOException e) {
            System.out.println("Error Reading File");
            System.out.println(e.toString());
        }
    }
}