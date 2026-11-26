package ch.admin.bazg.prezius.matchmaking.application.implementation.legacyowners;

import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.GetUnmatchedLegacyOwnersUseCase;
import ch.admin.bazg.prezius.matchmaking.application.ports.input.UnmatchedLegacyOwnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.application.ports.out.external.GetUnmatchedLegacyOwnersPort;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.PagedUnmatchedLegacyOwners;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
class GetUnmatchedLegacyOwnersHandler implements GetUnmatchedLegacyOwnersUseCase {

    private final GetUnmatchedLegacyOwnersPort getUnmatchedLegacyOwnersPort;

    @Override
    public PagedUnmatchedLegacyOwners search(final UnmatchedLegacyOwnerSearchCriteria searchCriteria) {
        return getUnmatchedLegacyOwnersPort.search(searchCriteria);
    }

}
