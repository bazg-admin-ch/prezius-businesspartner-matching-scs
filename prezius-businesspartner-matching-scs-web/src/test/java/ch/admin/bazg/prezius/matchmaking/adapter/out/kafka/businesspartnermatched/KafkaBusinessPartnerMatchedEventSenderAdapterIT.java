package ch.admin.bazg.prezius.matchmaking.adapter.out.kafka.businesspartnermatched;

import ch.admin.bazg.prezius.event.bpmatching.PreziusBusinessPartnerMatchedEvent;
import ch.admin.bazg.prezius.matchmaking.common.ITBase;
import ch.admin.bit.jeap.messaging.transactionaloutbox.outbox.TransactionalOutbox;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertWith;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class KafkaBusinessPartnerMatchedEventSenderAdapterIT extends ITBase {

    @Autowired
    private KafkaBusinessPartnerMatchedEventSenderAdapter adapter;
    @MockitoBean
    private TransactionalOutbox outbox;
    @Captor
    private ArgumentCaptor<PreziusBusinessPartnerMatchedEvent> eventCaptor;

    @Test
    void whenRegistrationIsCreated_thenAvroEventIsBuiltAndPublished() {
        final var legacyOwnerIds = List.of(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID());
        final var businessPartnerId = "BP-456";

        adapter.sendBusinessPartnerMatchedEvent(legacyOwnerIds, businessPartnerId);

        verify(outbox).sendMessage(eventCaptor.capture(), eq(PreziusBusinessPartnerMatchedEvent.TypeRef.DEFAULT_TOPIC));

        assertWith(eventCaptor.getValue(), event -> {
            assertThat(event).isNotNull();
            assertThat(event.getReferences().getBusinessPartnerReference().getBusinessPartnerId()).isEqualTo(businessPartnerId);
            assertThat(event.getReferences().getLegacyOwnerReferences().getFirst().getLegacyOwnerId()).isEqualTo(legacyOwnerIds.getFirst().toString());
        });
    }

}