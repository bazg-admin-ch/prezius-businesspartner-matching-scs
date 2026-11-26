package ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase;

import ch.admin.bazg.prezius.matchmaking.application.ports.input.BusinessPartnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;

@Validated
public interface SearchBusinessPartnersUseCase {

    Page<BusinessPartner> search(@NotNull @Valid BusinessPartnerSearchCriteria searchCriteria);

}