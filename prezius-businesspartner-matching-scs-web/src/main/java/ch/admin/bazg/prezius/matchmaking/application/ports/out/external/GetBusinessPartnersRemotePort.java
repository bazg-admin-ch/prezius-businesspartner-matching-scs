package ch.admin.bazg.prezius.matchmaking.application.ports.out.external;



import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;

import java.util.List;
import java.util.Optional;

public interface GetBusinessPartnersRemotePort {

    List<BusinessPartner> getAll();

    Optional<BusinessPartner> getById(String businessPartnerId);
}
