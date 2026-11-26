package ch.admin.bazg.prezius.matchmaking.domain.valueobjects;

import lombok.Builder;

import java.util.List;

@Builder(toBuilder = true)
public record PagedUnmatchedLegacyOwners(
        int totalCount,
        int pageIndex,
        int pageSize,
        List<LegacyOwner> items
) {
}
