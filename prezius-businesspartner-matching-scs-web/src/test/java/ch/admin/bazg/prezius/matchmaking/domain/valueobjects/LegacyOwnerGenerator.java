package ch.admin.bazg.prezius.matchmaking.domain.valueobjects;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.function.UnaryOperator;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
class LegacyOwnerGenerator {

    public static LegacyOwner generate() {
        return generate(null);
    }

    public static LegacyOwner generate(final UnaryOperator<LegacyOwner.LegacyOwnerBuilder> decorator) {
        final var legacyOwner = LegacyOwner.builder()
                                           .id(UUID.randomUUID())
                                           .name("Rolex")
                                           .matchedBusinessPartnerId(null)
                                           .matchedAt(null)
                                           .addressStreet1("Rue Rue du soleil la Rochette")
                                           .addressStreet2("17b")
                                           .addressStreet3("Apartment 1")
                                           .addressZipCode("6124")
                                           .addressCity("Genève")
                                           .addressCountry("Svizzera")
                                           .phoneNumber1("0123456789")
                                           .phoneNumber2("457655444")
                                           .phoneNumberInternational("+410123456789")
                                           .email("office@rolex.ch")
                                           .remark("Former street: abc")
                                           .contactPerson("Fernandinho Lumaca")
                                           .addedAt(LocalDateTime.of(2025, 4, 20, 15, 30, 4))
                                           .registeredAt(LocalDateTime.of(2025, 4, 20, 15, 30, 4))
                                           .registrations(List.of(RegistrationGenerator.generate()))
                                           .build();
        if (decorator != null) {
            return decorator.apply(legacyOwner.toBuilder()).build();
        }
        return legacyOwner;
    }

}
