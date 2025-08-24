package com.maven.assignment;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            InputStream inputStream = Main.class.getClassLoader().getResourceAsStream("input.txt");
            if (inputStream == null) {
                System.err.println("input file not found");
                return;
            }

            String text = new String(inputStream.readAllBytes());
            inputStream.close();

            text = text.toLowerCase();
            text = text.replaceAll("[^a-zA-Z0-9\\s]", " ");

            String[] words = text.split("\\s+");

            Map<String, Integer> freqMap = new HashMap<>();
            for (String word : words) {
                if (!word.isEmpty()) {
                    freqMap.put(word, freqMap.getOrDefault(word, 0) + 1);
                }
            }

            List<Map.Entry<String, Integer>> sortedEntries = new ArrayList<>(freqMap.entrySet());
            sortedEntries.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));


            Path outputDir = Paths.get("target/output");
            Files.createDirectories(outputDir);


            Path outputPath = outputDir.resolve("output.txt");
            BufferedWriter writer = Files.newBufferedWriter(outputPath);

            for (Map.Entry<String, Integer> entry : sortedEntries) {
                writer.write(entry.getKey() + ": " + entry.getValue());
                writer.newLine();
            }

            writer.close();
            System.out.println("Word analyzer complete. Output is in:  " + outputPath.toAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
