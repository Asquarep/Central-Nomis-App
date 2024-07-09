package org.nomis.central;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;

import java.io.File;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Collections;

@SpringBootApplication
@EnableJpaAuditing
@EnableAsync
public class NomisCentralApplication {
    public static String userDir = System.getProperty ("user.dir");

    public static void main(String[] args) {
        SpringApplication springApplication = new SpringApplication(new Class[]{NomisCentralApplication.class});
        //Externalizing db config and order resources
        springApplication.setDefaultProperties(Collections.singletonMap("spring.config.additional-location", userDir + File.separator + "nomis-config.yml"));
        springApplication.run(args);
    }

}
