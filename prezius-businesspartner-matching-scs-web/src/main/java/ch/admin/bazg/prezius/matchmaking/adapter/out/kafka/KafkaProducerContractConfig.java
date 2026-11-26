package ch.admin.bazg.prezius.matchmaking.adapter.out.kafka;

import ch.admin.bazg.prezius.event.bpmatching.PreziusBusinessPartnerMatchedEvent;
import ch.admin.bit.jeap.messaging.annotations.JeapMessageProducerContracts;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Configuration;

@JeapMessageProducerContracts({
        PreziusBusinessPartnerMatchedEvent.TypeRef.class
})
@Configuration
@NoArgsConstructor(access = AccessLevel.PACKAGE)
public class KafkaProducerContractConfig {

    public static final String SYSTEM_NAME = "PREZIUS";
    public static final String SERVICE_NAME = "prezius-businesspartner-matching-scs";
}
