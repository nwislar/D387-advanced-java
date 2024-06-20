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


//    List<String> welcomeMessages = new ArrayList<>();
    ExecutorService messageExecutor=newFixedThreadPool(2);
//    public List<String> getWelcomeMessage() {
//        Properties properties=new Properties();
//        messageExecutor.execute(()-> {
//            try {
//                InputStream messageFR = new ClassPathResource("translation_fr_CA.properties").getInputStream();
//                properties.load(messageFR);
//                welcomeMessages.add(properties.getProperty("welcome"));
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        });
//        messageExecutor.execute(()-> {
//            try {
//                InputStream messageEN = new ClassPathResource("translation_en_US.properties").getInputStream();
//                properties.load(messageEN);
//                welcomeMessages.add(properties.getProperty("welcome"));
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        });
//        return welcomeMessages;
//    }
//    public void run(){
//        getWelcomeMessage();
//        System.out.println(welcomeMessages);
//    }
}
