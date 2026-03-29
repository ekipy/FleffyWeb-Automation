package utils;

import java.util.Random;

import com.github.javafaker.Faker;
import models.User;

public class DataGenerator {
    static Faker faker = new Faker();

    public static String generateIndonesianPhoneNumber() {
        Random random = new Random();

        String[] prefix = {"081", "082", "083", "085", "087", "088", "089"};

        String chosenPrefix = prefix[random.nextInt(prefix.length)];

        StringBuilder number = new StringBuilder(chosenPrefix);

        for (int i = 0; i < 8; i++) {
            number.append(random.nextInt(10));
        }

        return number.toString();
    }

    public static User generatedValidData(){
        User user = new User();

        user.namalengkap = faker.name().fullName();
        user.email = "test" + System.currentTimeMillis() + "@gmail.com";
        user.nomorhp = generateIndonesianPhoneNumber();
        user.provinsi = "Jawa Barat";
        user.kotakab = "Cirebon";
        user.username = faker.name().username();
        user.password = "Password123@";
        user.konfirmPassword = user.password;

        return user;
    }
}
