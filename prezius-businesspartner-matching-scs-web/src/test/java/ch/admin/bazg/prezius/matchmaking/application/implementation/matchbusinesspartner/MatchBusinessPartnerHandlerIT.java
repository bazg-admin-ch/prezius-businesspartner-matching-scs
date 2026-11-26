package ch.admin.bazg.prezius.matchmaking.application.implementation.matchbusinesspartner;

import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.MatchBusinessPartnerUseCase;
import ch.admin.bazg.prezius.matchmaking.application.ports.out.message.SendBusinessPartnerMatchedEventPort;
import ch.admin.bazg.prezius.matchmaking.common.ITBase;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.verify;

@RequiredArgsConstructor(onConstructor_ = @Autowired)
class MatchBusinessPartnerHandlerIT extends ITBase {

    @MockitoBean
    private final SendBusinessPartnerMatchedEventPort eventPort;

    private final MatchBusinessPartnerHandler handlerUnderTest;

    @Test
    void shouldSendBusinessPartnerMatchedEvent() {
        final List<UUID> legacyOwnerIds = List.of(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID());
        final String businessPartnerId = "BP-123";
        final var input = new MatchBusinessPartnerUseCase.Input(legacyOwnerIds, businessPartnerId);

        handlerUnderTest.process(input);

        verify(eventPort).sendBusinessPartnerMatchedEvent(legacyOwnerIds, businessPartnerId);
    }

}