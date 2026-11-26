package ch.admin.bazg.prezius.matchmaking.application.implementation.matchbusinesspartner;

import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.MatchBusinessPartnerUseCase;
import ch.admin.bazg.prezius.matchmaking.application.ports.out.message.SendBusinessPartnerMatchedEventPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class MatchBusinessPartnerHandler implements MatchBusinessPartnerUseCase {

    private final SendBusinessPartnerMatchedEventPort sendBusinessPartnerMatchedEventPort;

    @Override
    public void process(final Input input) {
        sendBusinessPartnerMatchedEventPort.sendBusinessPartnerMatchedEvent(input.legacyOwnerIds(), input.businessPartnerId());
    }
}
