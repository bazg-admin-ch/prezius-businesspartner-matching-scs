package ch.admin.bazg.prezius.matchmaking.adapter.out.kafka.businesspartnermatched;

import ch.admin.bazg.prezius.event.bpmatching.PreziusBusinessPartnerMatchedEvent;
import ch.admin.bazg.prezius.matchmaking.application.ports.out.message.SendBusinessPartnerMatchedEventPort;
import ch.admin.bit.jeap.messaging.transactionaloutbox.outbox.TransactionalOutbox;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
class KafkaBusinessPartnerMatchedEventSenderAdapter implements SendBusinessPartnerMatchedEventPort {

    private final TransactionalOutbox outbox;

    @Override
    @Transactional
    public void sendBusinessPartnerMatchedEvent(final List<UUID> legacyOwnerIds, final String businessPartnerId) {
        final var event = PreziusBusinessPartnerMatchedEventBuilder.create()
                                                                   .businessPartnerId(businessPartnerId)
                                                                   .legacyOwnerIds(legacyOwnerIds)
                                                                   .idempotenceId(UUID.randomUUID().toString())
                                                                   .build();
        outbox.sendMessage(event, PreziusBusinessPartnerMatchedEvent.TypeRef.DEFAULT_TOPIC);
    }
}
