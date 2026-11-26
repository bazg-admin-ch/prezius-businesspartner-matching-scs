package ch.admin.bazg.prezius.matchmaking.adapter.out.rest.legacyowners;

import au.com.dius.pact.consumer.dsl.PactBuilder;
import au.com.dius.pact.consumer.dsl.PactDslJsonBody;
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.PactSpecVersion;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;
import ch.admin.bazg.prezius.matchmaking.application.ports.input.UnmatchedLegacyOwnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.common.PactConsumerBaseTest;
import ch.admin.bit.jeap.messaging.transactionaloutbox.messaging.OutboxMessagingConfig;
import ch.admin.bit.jeap.messaging.transactionaloutbox.outbox.OutboxConfig;
import ch.admin.bit.jeap.messaging.transactionaloutbox.scheduling.OutboxSchedulingConfig;
import ch.admin.bit.jeap.messaging.transactionaloutbox.transaction.OutboxTransactionConfig;
import ch.admin.bit.jeap.security.resource.semanticAuthentication.SemanticApplicationRole;
import ch.admin.bit.jeap.security.resource.token.JeapAuthenticationContext;
import ch.admin.bit.jeap.security.test.client.MockJeapOAuth2RestClientBuilderFactory;
import ch.admin.bit.jeap.security.test.jws.JwsBuilderFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;

import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
        "adapters.legacy-owners.service-url=http://localhost:8888/prezius-register/public-api/legacy-owners/unmatched",
        "adapters.datahub.business-partner-service-url=http://localhost:8888/api/v4/businesspartner",
        "adapters.datahub.business-partner-role-emk-code=ZKH16"
})
@ExtendWith(PactConsumerTestExt.class)
@EnableAutoConfiguration(exclude = {
        OutboxSchedulingConfig.class,
        OutboxTransactionConfig.class,
        OutboxMessagingConfig.class,
        OutboxConfig.class
})
@PactTestFor(pactVersion = PactSpecVersion.V4)
public class UnmatchedLegacyOwnersPactConsumerTest extends PactConsumerBaseTest {

    static final String PROVIDER = "bazg-prezius-register-scs";
    static final String API_PATH = "/prezius-register/public-api/legacy-owners/unmatched";

    @Autowired
    MockJeapOAuth2RestClientBuilderFactory mockRestClientBuilderFactory;
    @Autowired
    GetUnmatchedLegacyOwnersAdapter getUnmatchedLegacyOwnersAdapter;

    String preziusRegisterScsToken;

    @BeforeEach
    void init(@Autowired final JwsBuilderFactory jwsBuilderFactory) {
        // We prepare access tokens with different authorizations to be used in the consumer tests
        preziusRegisterScsToken = jwsBuilderFactory
                .createValidForFixedLongPeriodBuilder("prezius-client", JeapAuthenticationContext.SYS)
                .withUserRoles(SemanticApplicationRole.builder()
                                                      .resource("registration")
                                                      .operation("read")
                                                      .system("prezius")
                                                      .build())
                .build()
                .serialize();
    }

    @Pact(provider = PROVIDER, consumer = CONSUMER)
    @SuppressWarnings("unused")
    public V4Pact getUnmatchedLegacyOwners(final PactBuilder builder) {
        final String legacyOwnerId = "93040300-e8c8-450e-862f-6bb84307995a";
        return builder
                .given("An unmatched LegacyOwner with id %s is present".formatted(legacyOwnerId))
                .expectsToReceiveHttpInteraction("A GET request to " + API_PATH, httpInteractionBuilder -> httpInteractionBuilder
                        .withRequest(httpRequestBuilder -> httpRequestBuilder
                                .headers(HttpHeaders.AUTHORIZATION, "Bearer " + preziusRegisterScsToken)
                                .method(HttpMethod.GET.name())
                                .queryParameter("pageIndex", 0)
                                .queryParameter("pageSize", 10)
                                .path(API_PATH))
                        .willRespondWith(httpResponseBuilder -> httpResponseBuilder
                                .status(HttpStatus.OK.value())
                                .header("Content-Type", "application/json")
                                .body(Objects.requireNonNull(new PactDslJsonBody()
                                                                     .integerType("totalCount", 1)
                                                                     .integerType("pageIndex", 0)
                                                                     .integerType("pageSize", 10)
                                                                     .minArrayLike("items", 1)
                                                                     .stringType("id", legacyOwnerId)
                                                                     .stringType("name", "John Doe")
                                                                     .stringType("addressStreet1", "Baker Street")
                                                                     .stringType("addressStreet2", "221B")
                                                                     .stringType("addressStreet3", "")
                                                                     .stringType("city", "London")
                                                                     .stringType("country", "United Kingdom")
                                                                     .stringType("zipcode", "1234")
                                                                     .stringType("phoneNumber1", "0123456789")
                                                                     .stringType("phoneNumber2", "457655444")
                                                                     .stringType("phoneNumberInternational", "+410123456789")
                                                                     .stringType("email", "office@rolex.ch")
                                                                     .closeArray()))))
                .toPact();
    }

    @Test
    @PactTestFor(pactMethod = "getUnmatchedLegacyOwners")
    void testBusinessPartnerWithRole() {
        mockRestClientBuilderFactory.getAuthTokenProvider().setAuthToken(preziusRegisterScsToken);
        assertThat(getUnmatchedLegacyOwnersAdapter.search(
                UnmatchedLegacyOwnerSearchCriteria.builder()
                                                  .pageSize(10)
                                                  .pageIndex(0)
                                                  .build()).items()).isNotEmpty();
    }

}
