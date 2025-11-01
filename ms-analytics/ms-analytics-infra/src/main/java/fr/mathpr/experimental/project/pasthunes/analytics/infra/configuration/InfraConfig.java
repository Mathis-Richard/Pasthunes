// file: `ms-analytics/ms-analytics-infra/src/main/java/fr/mathpr/analytics/infra/InfraPropertiesConfig.java`
package fr.mathpr.experimental.project.pasthunes.analytics.infra.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource(value = "classpath:infra.properties")
public class InfraConfig {

}
