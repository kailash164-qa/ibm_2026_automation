package utills;

import com.github.javafaker.Faker;

public class FakerUtil {
	

static Faker faker = new Faker();

    public static String randomName() {
        return faker.name().fullName();
    }

    public static String randomJob() {
        return faker.job().position();
    }


}
