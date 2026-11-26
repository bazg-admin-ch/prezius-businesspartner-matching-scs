package ch.admin.bazg.prezius.matchmaking.domain.valueobjects;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Builder(toBuilder = true)
public record LegacyOwner(
        UUID id,
        String name,
        String matchedBusinessPartnerId,
        LocalDateTime matchedAt,
        String addressStreet1,
        String addressStreet2,
        String addressStreet3,
        String addressZipCode,
        String addressCity,
        String addressCountry,
        String phoneNumber1,
        String phoneNumber2,
        String phoneNumberInternational,
        String email,
        String remark,
        String contactPerson,
        LocalDateTime addedAt,
        LocalDateTime registeredAt,
        List<Registration> registrations
) {
}
