package utilities;

import org.apache.commons.lang3.RandomStringUtils;

public class RandomDataGenerator {
    public static String randomString() {
        return RandomStringUtils.randomAlphabetic(8);
    }

    public static String randomNumber() {
        return RandomStringUtils.randomNumeric(5);
    }

    public static String randomAlphaNumeric() {
        String s = RandomStringUtils.randomAlphabetic(2);
        String n = RandomStringUtils.randomNumeric(3);
        return (n + s);
    }
    public static String randAlphaNumSpec() {
        String s = RandomStringUtils.randomAlphabetic(2);
        String n = RandomStringUtils.randomNumeric(3);
        return (n +"@"+ s+"*");
    }

}
