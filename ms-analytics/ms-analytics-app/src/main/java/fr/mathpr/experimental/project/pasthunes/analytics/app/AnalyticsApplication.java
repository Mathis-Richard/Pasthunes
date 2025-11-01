package fr.mathpr.experimental.project.pasthunes.analytics.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication(scanBasePackages = "fr.mathpr.experimental.project.pasthunes.analytics")
@EntityScan("fr.mathpr.experimental.project.pasthunes.analytics")
@EnableJpaRepositories(basePackages = "fr.mathpr.experimental.project.pasthunes.analytics")
public class AnalyticsApplication {
    public static void main(String[] args) {
        SpringApplication.run(AnalyticsApplication.class, args);
    }
}
