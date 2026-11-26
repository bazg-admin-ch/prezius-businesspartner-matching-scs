package ch.admin.bazg.prezius.matchmaking.adapter.out.rest.legacyowners;

import lombok.Builder;

import java.time.LocalDate;
import java.util.UUID;

@Builder(toBuilder = true)
record UnmatchedLegacyOwnersRegistrationDto(
        UUID id,
        String businessId,
        long shabSequenceNumber,
        String type,
        String subType,
        LocalDate registeredOn,
        String status
) {
}
