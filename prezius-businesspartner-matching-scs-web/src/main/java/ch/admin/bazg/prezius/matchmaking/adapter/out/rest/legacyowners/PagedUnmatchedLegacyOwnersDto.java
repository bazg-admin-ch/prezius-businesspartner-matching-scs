package ch.admin.bazg.prezius.matchmaking.adapter.out.rest.legacyowners;

import lombok.Builder;

import java.util.List;

@Builder(toBuilder = true)
record PagedUnmatchedLegacyOwnersDto(
        int totalCount,
        int pageIndex,
        int pageSize,
        List<UnmatchedLegacyOwnerDto> items
) {
}
