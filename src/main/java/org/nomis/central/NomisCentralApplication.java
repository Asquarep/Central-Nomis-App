package org.nomis.central;

import lombok.extern.slf4j.Slf4j;
import org.nomis.central.config.AuditorAwareImpl;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

import java.io.File;
import java.security.SecureRandom;
import java.sql.*;
import java.util.Base64;
import java.util.Collections;

@SpringBootApplication
@EnableAsync
@Slf4j
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
@EnableGlobalMethodSecurity
public class NomisCentralApplication {
    public static String userDir = System.getProperty ("user.dir");

    public static void main(String[] args) {
        SpringApplication springApplication = new SpringApplication(new Class[]{NomisCentralApplication.class});
        //Externalizing db config and order resources
        springApplication.setDefaultProperties(Collections.singletonMap("spring.config.additional-location", userDir + File.separator + "nomis-config.yml"));
        springApplication.run(args);
    }



    @Bean
    public AuditorAware<String> auditorAware() {
        return new AuditorAwareImpl();
    }
}
