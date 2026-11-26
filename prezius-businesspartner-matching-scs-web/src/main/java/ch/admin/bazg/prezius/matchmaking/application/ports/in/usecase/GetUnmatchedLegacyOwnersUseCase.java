package ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase;

import ch.admin.bazg.prezius.matchmaking.application.ports.input.UnmatchedLegacyOwnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.PagedUnmatchedLegacyOwners;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;

@Validated
public interface GetUnmatchedLegacyOwnersUseCase {
    PagedUnmatchedLegacyOwners search(@NotNull @Valid UnmatchedLegacyOwnerSearchCriteria searchCriteria);
}
