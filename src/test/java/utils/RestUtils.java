package utils;

import org.apache.commons.lang3.RandomStringUtils;

public class RestUtils  {
    public static String getFirstName(){
        String generatedString = RandomStringUtils.randomAlphabetic(1);
        return("Joe"+generatedString);
    }

    public static String getLastName(){
        String generatedString = RandomStringUtils.randomAlphabetic(1);
        return("Doe"+generatedString);
    }

    public static String getUserName(){
        String generatedString = RandomStringUtils.randomAlphabetic(3);
        return("John"+generatedString);
    }

    public static String getPasswordName(){
        String generatedString = RandomStringUtils.randomAlphabetic(1);
        return("John"+generatedString);
    }

    public static String getEmail(){
        String generatedString = RandomStringUtils.randomAlphabetic(1);
        return(generatedString+"@gmail.com");
    }
}
