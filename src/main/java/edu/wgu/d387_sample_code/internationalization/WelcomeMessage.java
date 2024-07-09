package edu.wgu.d387_sample_code.internationalization;

import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ExecutorService;

import static java.util.concurrent.Executors.newFixedThreadPool;
@Component
public class WelcomeMessage {
private Locale locale;
private ResourceBundle resourceBundle;
public String message;

    public WelcomeMessage(){}
    public WelcomeMessage(String language, String country) {
        locale = new Locale(language, country);
        resourceBundle = ResourceBundle.getBundle("translation", locale);

    }
    public static List<String> welcomeMessages = new ArrayList<>();
public List<String> getWelcomeMessage(){
     message = resourceBundle.getString("welcome");
     welcomeMessages.add(message);
     return welcomeMessages;
}
}
