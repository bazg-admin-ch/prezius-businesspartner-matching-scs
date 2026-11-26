package ch.admin.bazg.prezius.matchmaking.application.ports.out.message;

import java.util.List;
import java.util.UUID;

public interface SendBusinessPartnerMatchedEventPort {

    void sendBusinessPartnerMatchedEvent(List<UUID> legacyOwnerId, String businessPartnerId);

}
