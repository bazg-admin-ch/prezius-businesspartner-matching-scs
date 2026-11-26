package ch.admin.bazg.prezius.matchmaking.adapter.in.kafka;

import ch.admin.bazg.prezius.common.kafka.consumer.PreziusMessageConsumer;
import ch.admin.bazg.prezius.matchmaking.common.event.DatahubBusinessPartnerCreatedEventGenerator;
import ch.admin.bazg.prezius.matchmaking.common.event.DatahubBusinessPartnerUpdatedEventGenerator;
import ch.admin.bit.jeap.messaging.avro.AvroMessage;
import ch.admin.bit.jeap.messaging.avro.security.AvroClassSecurity;
import ch.admin.ezv.datahub.businesspartner.infrastructure.kafka.event.DatahubBusinesspartnerCreatedEvent;
import ch.admin.ezv.datahub.businesspartner.infrastructure.kafka.event.DatahubBusinesspartnerUpdatedEvent;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.support.Acknowledgment;

import java.util.function.Consumer;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@SuppressWarnings("unchecked")
@ExtendWith(MockitoExtension.class)
class KafkaEventConsumerTest {

    @InjectMocks
    private KafkaEventConsumer consumerUnderTest;

    @Mock
    private DatahubBusinessPartnerCreatedEventAdapter datahubBusinesspartnerCreatedEventAdapter;
    @Mock
    private DatahubBusinessPartnerUpdatedEventAdapter datahubBusinesspartnerUpdatedEventAdapter;
    @Mock
    private Acknowledgment ack;

    @Mock
    private PreziusMessageConsumer preziusMessageConsumer;

    @BeforeAll
    static void installAvroClassWhitelist() {
        AvroClassSecurity.installDefaultIfMissing();
    }

    @Test
    void whenConsumeDatahubBusinessPartnerCreatedEvent_thenCallAdapter() {
        final DatahubBusinessPartnerCreatedEventGenerator generator = new DatahubBusinessPartnerCreatedEventGenerator();
        final DatahubBusinesspartnerCreatedEvent event = generator.generate("12345");

        consumerUnderTest.consume(event, ack);

        final ArgumentCaptor<Consumer<AvroMessage>> argumentCaptor = ArgumentCaptor.forClass(Consumer.class);
        verify(preziusMessageConsumer).consumeWithErrorHandling(argumentCaptor.capture(), any(), any());
        argumentCaptor.getValue().accept(event);
        verify(datahubBusinesspartnerCreatedEventAdapter).process(event);
    }

    @Test
    void whenConsumeDatahubBusinessPartnerUpdatedEvent_thenCallAdapter() {
        final DatahubBusinessPartnerUpdatedEventGenerator generator = new DatahubBusinessPartnerUpdatedEventGenerator();
        final DatahubBusinesspartnerUpdatedEvent event = generator.generate("12345");

        consumerUnderTest.consume(event, ack);

        final ArgumentCaptor<Consumer<AvroMessage>> argumentCaptor = ArgumentCaptor.forClass(Consumer.class);
        verify(preziusMessageConsumer).consumeWithErrorHandling(argumentCaptor.capture(), any(), any());
        argumentCaptor.getValue().accept(event);
        verify(datahubBusinesspartnerUpdatedEventAdapter).process(event);
    }
}
