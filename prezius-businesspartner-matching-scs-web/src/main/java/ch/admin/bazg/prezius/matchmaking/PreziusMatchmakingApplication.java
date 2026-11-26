package ch.admin.bazg.prezius.matchmaking;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.core.Ordered;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.resilience.annotation.EnableResilientMethods;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EntityScan
@EnableJpaRepositories
@EnableTransactionManagement(order = Ordered.LOWEST_PRECEDENCE - 1)
@EnableResilientMethods
@Slf4j
public class PreziusMatchmakingApplication {

    public static void main(String[] args) {

        Environment env = SpringApplication.run(PreziusMatchmakingApplication.class, args).getEnvironment();

        if (env.matchesProfiles("local")) {
            log.info("""
                             ----------------------------------------------------------
                             \t\
                             {} is running! &#9825;\s
                             \t\
                                         
                             \tFrontend (npm): \t\thttp://localhost:4221
                             \tFrontend (bundled): \thttp://localhost:8421{}
                             \tSwaggerUI: \t\t\t\thttp://localhost:{}{}/swagger-ui.html?urls.primaryName=Service%20API
                             \t\
                             Profile(s): \t\t\t{}\
                                         
                             ----------------------------------------------------------""",
                     env.getProperty("spring.application.name"),
                     env.getProperty("server.servlet.context-path"),
                     env.getProperty("server.port"),
                     env.getProperty("server.servlet.context-path"),
                     env.getActiveProfiles());
        }
    }
}
