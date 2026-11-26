package ch.admin.bazg.prezius.matchmaking.domain.valueobjects;

import ch.admin.bazg.prezius.common.domain.register.MarkType;
import ch.admin.bazg.prezius.common.domain.register.RegistrationType;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.UUID;
import java.util.function.UnaryOperator;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
class RegistrationGenerator {

    public static Registration generate() {
        return generate(null);
    }

    public static Registration generate(final UnaryOperator<Registration.RegistrationBuilder> decorator) {
        final var registration = Registration.builder()
                                             .id(UUID.randomUUID())
                                             .businessId("VM-514364-f32")
                                             .shabSequenceNumber(71734)
                                             .type(RegistrationType.MARK)
                                             .subType(MarkType.ASSAYERS_MARK)
                                             .build();
        if (decorator != null) {
            return decorator.apply(registration.toBuilder()).build();
        }
        return registration;
    }

}
