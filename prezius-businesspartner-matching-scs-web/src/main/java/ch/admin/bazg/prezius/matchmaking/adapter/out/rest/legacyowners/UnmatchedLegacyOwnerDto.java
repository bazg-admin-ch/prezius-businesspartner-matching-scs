package ch.admin.bazg.prezius.matchmaking.adapter.out.rest.legacyowners;

import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Builder(toBuilder = true)
record UnmatchedLegacyOwnerDto(
        UUID id,
        String name,
        String addressStreet1,
        String addressStreet2,
        String addressStreet3,
        String city,
        String country,
        String zipcode,
        String phoneNumber1,
        String phoneNumber2,
        String phoneNumberInternational,
        String email,
        List<UnmatchedLegacyOwnersRegistrationDto> registrations
) {
}
