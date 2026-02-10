package org.example.util;

import com.github.javafaker.Faker;

import java.io.FileWriter;

public class CsvGenerator {
    public static void main(String[] args) throws Exception {
        Faker faker = new Faker();
        FileWriter writer = new FileWriter("users.csv");

        writer.write("name,lastname\n");
        for (int i = 0; i < 600; i++) {
            writer.write(faker.name().firstName() + "," +
                    faker.name().lastName() + "\n");
        }
        writer.close();
    }
}
