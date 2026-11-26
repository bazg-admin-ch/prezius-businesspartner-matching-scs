package ch.admin.bazg.prezius.matchmaking.application.implementation.synchronizebusinesspartners;

import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.SynchronizeBusinessPartnersUseCase;
import ch.admin.bazg.prezius.matchmaking.application.ports.out.external.GetBusinessPartnersRemotePort;
import ch.admin.bazg.prezius.matchmaking.application.ports.out.persistence.StoreBusinessPartnersPort;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
@Transactional
class SynchronizeBusinessPartnersHandler implements SynchronizeBusinessPartnersUseCase {

    private final GetBusinessPartnersRemotePort getBusinessPartnersRemotePort;
    private final StoreBusinessPartnersPort storeBusinessPartnersPort;

    @Override
    public void synchronizeOne(final String businessPartnerId) {
        getBusinessPartnersRemotePort.getById(businessPartnerId).ifPresentOrElse(
                storeBusinessPartnersPort::store,
                () -> log.warn("Synchronization failed: Business partner with ID '{}' not found in remote data hub.", businessPartnerId));
    }

    @Override
    public void synchronizeAll() {
        final List<BusinessPartner> businessPartners = getBusinessPartnersRemotePort.getAll();
        storeBusinessPartnersPort.storeAll(businessPartners);
    }
}
