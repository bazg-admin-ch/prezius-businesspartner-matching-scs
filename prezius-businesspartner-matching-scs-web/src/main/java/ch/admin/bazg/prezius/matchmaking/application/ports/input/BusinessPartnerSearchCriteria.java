package ch.admin.bazg.prezius.matchmaking.application.ports.input;

import lombok.Builder;

@Builder
public record BusinessPartnerSearchCriteria(
        int pageIndex,
        int pageSize,
        String nameFilter,     // contains, ignore-case
        String streetFilter,   // contains, ignore-case
        String cityFilter,     // contains, ignore-case
        String countryFilter,  // contains, ignore-case
        String idFilter        // equals
) {}