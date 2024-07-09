package edu.wgu.d387_sample_code.controller;

import edu.wgu.d387_sample_code.internationalization.TimeZone;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;



@CrossOrigin("http://localhost:4200")
@RestController
@RequestMapping()
public class TimeZoneController {
    @GetMapping("timezone")
    public ResponseEntity<List<String>> getTimeZones() {
        TimeZone timeZone = new TimeZone();
        timeZone.getTimeZone();
        return ResponseEntity.ok(TimeZone.timeZones);
    }
}
