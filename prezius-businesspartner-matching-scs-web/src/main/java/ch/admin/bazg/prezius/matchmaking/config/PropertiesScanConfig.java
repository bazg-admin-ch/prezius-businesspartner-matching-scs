package ch.admin.bazg.prezius.matchmaking.config;

import ch.admin.bazg.prezius.matchmaking.PreziusMatchmakingApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationPropertiesScan(basePackageClasses = PreziusMatchmakingApplication.class)
class PropertiesScanConfig {
}
