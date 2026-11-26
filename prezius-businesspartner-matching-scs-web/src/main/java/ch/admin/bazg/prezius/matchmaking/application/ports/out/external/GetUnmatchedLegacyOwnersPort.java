package ch.admin.bazg.prezius.matchmaking.application.ports.out.external;

import ch.admin.bazg.prezius.matchmaking.application.ports.input.UnmatchedLegacyOwnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.PagedUnmatchedLegacyOwners;

public interface GetUnmatchedLegacyOwnersPort {
    PagedUnmatchedLegacyOwners search(UnmatchedLegacyOwnerSearchCriteria searchCriteria);
}
