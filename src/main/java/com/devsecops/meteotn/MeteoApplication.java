package com.devsecops.meteotn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MeteoApplication {

    private static final String TEST_ONLY_SECRET = "LEAK_TEST_CANARY_7F3A91";
    public static void main(String[] args) {
        SpringApplication.run(MeteoApplication.class, args);
    }
}
