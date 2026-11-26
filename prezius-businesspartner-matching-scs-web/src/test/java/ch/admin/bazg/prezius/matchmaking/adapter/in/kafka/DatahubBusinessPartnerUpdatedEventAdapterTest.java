package ch.admin.bazg.prezius.matchmaking.adapter.in.kafka;

import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.SynchronizeBusinessPartnersUseCase;
import ch.admin.bazg.prezius.matchmaking.common.event.DatahubBusinessPartnerUpdatedEventGenerator;
import ch.admin.bit.jeap.messaging.avro.security.AvroClassSecurity;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class DatahubBusinessPartnerUpdatedEventAdapterTest {

    private final DatahubBusinessPartnerUpdatedEventGenerator generator = new DatahubBusinessPartnerUpdatedEventGenerator();
    private static final String BUSINESS_PARTNER_ID = UUID.randomUUID().toString();

    @Mock
    private SynchronizeBusinessPartnersUseCase synchronizeBusinessPartnersUseCase;
    @InjectMocks
    private DatahubBusinessPartnerUpdatedEventAdapter adapterUnderTest;

    @BeforeAll
    static void installAvroClassWhitelist() {
        AvroClassSecurity.installDefaultIfMissing();
    }

    @Test
    void whenReceiveEvent_thenCallUseCase() {
        adapterUnderTest.process(this.generator.generate(BUSINESS_PARTNER_ID));

        verify(synchronizeBusinessPartnersUseCase).synchronizeOne(BUSINESS_PARTNER_ID);
    }
}
