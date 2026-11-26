package ch.admin.bazg.prezius.matchmaking.domain.valueobjects;

import ch.admin.bazg.prezius.common.domain.register.RegistrationDetailType;
import ch.admin.bazg.prezius.common.domain.register.RegistrationType;
import lombok.Builder;

import java.time.LocalDate;
import java.util.UUID;

@Builder(toBuilder = true)
public record Registration(
        UUID id,
        String businessId,
        long shabSequenceNumber,
        LocalDate registeredOn,
        RegistrationType type,
        RegistrationDetailType subType,
        RegistrationStatus status
) {
}
