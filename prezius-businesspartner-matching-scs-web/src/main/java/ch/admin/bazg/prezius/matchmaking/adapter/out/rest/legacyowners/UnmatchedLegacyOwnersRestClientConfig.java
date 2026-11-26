package ch.admin.bazg.prezius.matchmaking.adapter.out.rest.legacyowners;

import ch.admin.bit.jeap.security.restclient.JeapOAuth2RestClientBuilderFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration
@RequiredArgsConstructor
class UnmatchedLegacyOwnersRestClientConfig {

    private final UnmatchedLegacyOwnersRestProperties unmatchedLegacyOwnersRestProperties;
    private final JeapOAuth2RestClientBuilderFactory restClientBuilderFactory;

    @Bean
    @Qualifier
    @Profile("!mock-restclient")
    public RestClient unmatchedLegacyOwnersRestClient() {
        final String registrationId = unmatchedLegacyOwnersRestProperties.registrationId();
        final String baseUrl = unmatchedLegacyOwnersRestProperties.serviceUrl();

        final var requestFactory = new JdkClientHttpRequestFactory();
        requestFactory.setReadTimeout(Duration.ofSeconds(5));

        return restClientBuilderFactory
                .createForClientRegistryId(registrationId)
                .requestFactory(requestFactory)
                .baseUrl(baseUrl)
                .build();
    }
}
