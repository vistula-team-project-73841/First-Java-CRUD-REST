
package com.eyup.crudweb;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class InfoController {

    @GetMapping("/api/info")
    public Map<String, String> getInfo() {
        return Map.of(
            "studentId", "73841",
            "applicationName", "First Java CRUD REST",
            "version", "1.0.0"
        );
    }
}
