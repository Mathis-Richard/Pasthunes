package fr.mathpr.experimental.project.pasthunes.producer.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;


@SpringBootApplication(scanBasePackages = "fr.mathpr.experimental.project.pasthunes.producer")
@EntityScan("fr.mathpr.experimental.project.pasthunes.producer")
public class ProducerApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProducerApplication.class, args);
    }
}
