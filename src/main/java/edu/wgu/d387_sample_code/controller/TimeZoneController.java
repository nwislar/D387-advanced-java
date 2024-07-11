package edu.wgu.d387_sample_code.controller;

import edu.wgu.d387_sample_code.internationalization.TimeZone;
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
public class TimeZoneController {

    private ExecutorService executor = Executors.newFixedThreadPool(1);
    @GetMapping("timezone")
    public ResponseEntity<List<String>> getTimeZones() {

        executor.execute(()-> {
            TimeZone timeZone = new TimeZone();
            timeZone.getTimeZone();
        });
        if (TimeZone.timeZones.isEmpty()) {
            return ResponseEntity.ok(TimeZone.timeZones);
        }
        TimeZone.timeZones.clear();
        return ResponseEntity.ok(TimeZone.timeZones);
    }
}
