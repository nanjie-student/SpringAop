package org.practice.springcoreaopandconcurrence;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@EnableCaching
public class SpringCoreAopandConcurrenceApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringCoreAopandConcurrenceApplication.class, args);
    }

}
