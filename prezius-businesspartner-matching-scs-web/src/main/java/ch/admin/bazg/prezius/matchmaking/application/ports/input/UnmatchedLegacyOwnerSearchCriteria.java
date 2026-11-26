package ch.admin.bazg.prezius.matchmaking.application.ports.input;

import lombok.Builder;

@Builder
public record UnmatchedLegacyOwnerSearchCriteria(
        int pageIndex,
        int pageSize,
        String numberFilter,
        String addressStreetFilter,
        String countryFilter,
        String cityFilter,
        String nameFilter
) {
}
