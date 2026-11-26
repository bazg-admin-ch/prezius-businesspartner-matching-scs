package ch.admin.bazg.prezius.matchmaking.application.implementation.search;

import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.SearchBusinessPartnersUseCase;
import ch.admin.bazg.prezius.matchmaking.application.ports.input.BusinessPartnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.application.ports.out.persistence.SearchBusinessPartnerPort;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ch.admin.bit.jeap.db.tx.TransactionalReadReplica;

@Component
@RequiredArgsConstructor
@TransactionalReadReplica
class SearchBusinessPartnersHandler implements SearchBusinessPartnersUseCase {

    private final SearchBusinessPartnerPort searchBusinessPartnerPort;

    @Override
    public Page<BusinessPartner> search(final BusinessPartnerSearchCriteria searchCriteria) {
        return searchBusinessPartnerPort.search(searchCriteria);
    }
}
