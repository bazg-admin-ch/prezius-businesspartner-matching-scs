package ch.admin.bazg.prezius.matchmaking.common.mocks;

import ch.admin.bazg.prezius.matchmaking.PreziusMatchmakingApplication;
import ch.admin.bit.jeap.messaging.mockkafka.KafkaMockTestConfig;
import ch.admin.bit.jeap.messaging.transactionaloutbox.messaging.OutboxMessagingConfig;
import ch.admin.bit.jeap.messaging.transactionaloutbox.outbox.OutboxConfig;
import ch.admin.bit.jeap.messaging.transactionaloutbox.outbox.TransactionalOutbox;
import ch.admin.bit.jeap.messaging.transactionaloutbox.scheduling.OutboxSchedulingConfig;
import ch.admin.bit.jeap.messaging.transactionaloutbox.transaction.OutboxTransactionConfig;
import org.mockito.Mockito;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.web.client.RestClient;


@Configuration
@EnableAutoConfiguration(exclude = {
        OutboxSchedulingConfig.class,
        OutboxTransactionConfig.class,
        OutboxMessagingConfig.class,
        OutboxConfig.class
})
@Import({KafkaMockTestConfig.class, PreziusMatchmakingApplication.class})
public class ITMockConfiguration {

    @Bean
    @Primary
    @Profile(MockProfiles.MOCK_MESSAGESENDER)
    public TransactionalOutbox transactionalOutbox() {
        return Mockito.mock();
    }

    @Bean
    @Primary
    @Profile(MockProfiles.MOCK_RESTCLIENT)
    public RestClient restClient() {
        return Mockito.mock();
    }

}
