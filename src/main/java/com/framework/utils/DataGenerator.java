package com.framework.utils;

import net.datafaker.Faker;
import java.util.Locale;
import java.util.UUID;

public class DataGenerator {
    private static final Faker faker = new Faker(new Locale("en-US"));

    private DataGenerator() {}

    public static String firstName() { return faker.name().firstName(); }
    public static String lastName() { return faker.name().lastName(); }
    public static String fullName() { return faker.name().fullName(); }
    public static String email() { return faker.internet().emailAddress(); }
    public static String uniqueEmail() { return "test-" + UUID.randomUUID().toString().substring(0, 8) + "@test.com"; }
    public static String jobTitle() { return faker.job().title(); }
    public static String companyName() { return faker.company().name(); }
    public static int randomInt(int min, int max) { return faker.number().numberBetween(min, max); }
    public static String uuid() { return UUID.randomUUID().toString(); }
    public static String password() { return faker.internet().password(8, 16, true, true, true); }
}
