package ch.admin.bazg.prezius.matchmaking.application.ports.out.persistence;

import ch.admin.bazg.prezius.matchmaking.application.ports.input.BusinessPartnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import org.springframework.data.domain.Page;

public interface SearchBusinessPartnerPort {

    Page<BusinessPartner> search(BusinessPartnerSearchCriteria searchCriteria);
}
