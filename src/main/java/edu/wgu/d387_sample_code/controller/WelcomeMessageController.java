package edu.wgu.d387_sample_code.controller;

import edu.wgu.d387_sample_code.internationalization.WelcomeMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@CrossOrigin("http://localhost:4200")
@RestController
@RequestMapping()
public class WelcomeMessageController {
    private ExecutorService executor = Executors.newFixedThreadPool(2);
@GetMapping("welcome")
    public ResponseEntity<List<String>> getWelcomeMessage() {

        executor.execute(()-> {
            WelcomeMessage messageEN = new WelcomeMessage("en", "US");
            messageEN.getWelcomeMessage();
    });
        executor.execute(()-> {
            WelcomeMessage messageFR = new WelcomeMessage("fr", "CA");
            messageFR.getWelcomeMessage();
    });
if (WelcomeMessage.welcomeMessages.isEmpty()) {
    return ResponseEntity.ok(WelcomeMessage.welcomeMessages);
}
WelcomeMessage.welcomeMessages.clear();
return ResponseEntity.ok(WelcomeMessage.welcomeMessages);
    }
}
