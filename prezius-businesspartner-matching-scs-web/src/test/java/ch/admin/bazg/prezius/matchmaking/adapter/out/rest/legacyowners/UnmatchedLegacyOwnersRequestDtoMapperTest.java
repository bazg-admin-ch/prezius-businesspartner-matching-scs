package ch.admin.bazg.prezius.matchmaking.adapter.out.rest.legacyowners;

import ch.admin.bazg.prezius.common.domain.register.LicenceType;
import ch.admin.bazg.prezius.common.domain.register.MarkType;
import ch.admin.bazg.prezius.common.domain.register.RegistrationDetailType;
import ch.admin.bazg.prezius.common.domain.register.RegistrationType;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.RegistrationStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertWith;

class UnmatchedLegacyOwnersRequestDtoMapperTest {

    UnmatchedLegacyOwnersRequestDtoMapper unmatchedLegacyOwnersRequestDtoMapper = new UnmatchedLegacyOwnersRequestDtoMapperImpl();

    @Test
    void shouldMapAllProperties() {
        final int totalCount = 12;
        final int pageIndex = 13;
        final int pageSize = 14;
        final List<UnmatchedLegacyOwnerDto> items = new ArrayList<>();
        final UnmatchedLegacyOwnerDto legacyOwner = UnmatchedLegacyOwnerDto.builder()

                                                                           .id(UUID.randomUUID())
                                                                           .name("name")
                                                                           .addressStreet1("addressStreet1")
                                                                           .addressStreet2("addressStreet2")
                                                                           .addressStreet3("addressStreet3")
                                                                           .city("addressCity")
                                                                           .country("addressCountry")
                                                                           .zipcode("addressZipCode")
                                                                           .phoneNumber1("phoneNumber1")
                                                                           .phoneNumber2("phoneNumber2")
                                                                           .phoneNumberInternational("phoneNumberInternational")
                                                                           .email("email")
                                                                           .registrations(new ArrayList<>())
                                                                           .build();
        items.add(legacyOwner);
        final UnmatchedLegacyOwnersRegistrationDto registrationDto = UnmatchedLegacyOwnersRegistrationDto.builder()
                                                                                                         .id(UUID.randomUUID())
                                                                                                         .shabSequenceNumber(123L)
                                                                                                         .businessId("businessId")
                                                                                                         .registeredOn(LocalDate.now())
                                                                                                         .status(RegistrationStatus.ACTIVE.name())
                                                                                                         .type(RegistrationType.AGREEMENT.name())
                                                                                                         .subType(LicenceType.ASSAYER_LICENCE.name())
                                                                                                         .build();
        legacyOwner.registrations().add(registrationDto);
        final PagedUnmatchedLegacyOwnersDto pagedUnmatchedLegacyOwners = PagedUnmatchedLegacyOwnersDto.builder()
                                                                                                      .totalCount(totalCount)
                                                                                                      .pageIndex(pageIndex)
                                                                                                      .pageSize(pageSize)
                                                                                                      .items(items)
                                                                                                      .build();
        assertWith(unmatchedLegacyOwnersRequestDtoMapper.toInternalModel(pagedUnmatchedLegacyOwners), responseWrapper -> {
            assertThat(responseWrapper.totalCount()).isEqualTo(totalCount);
            assertThat(responseWrapper.pageIndex()).isEqualTo(pageIndex);
            assertThat(responseWrapper.pageSize()).isEqualTo(pageSize);
            assertThat(responseWrapper.items()).hasSize(1);
            assertWith(responseWrapper.items().getFirst(), legacyOwnerResponse -> {
                assertThat(legacyOwnerResponse.id()).isEqualTo(legacyOwner.id());
                assertThat(legacyOwnerResponse.name()).isEqualTo(legacyOwner.name());
                assertThat(legacyOwnerResponse.addressStreet1()).isEqualTo(legacyOwner.addressStreet1());
                assertThat(legacyOwnerResponse.addressStreet2()).isEqualTo(legacyOwner.addressStreet2());
                assertThat(legacyOwnerResponse.addressStreet3()).isEqualTo(legacyOwner.addressStreet3());
                assertThat(legacyOwnerResponse.addressCity()).isEqualTo(legacyOwner.city());
                assertThat(legacyOwnerResponse.addressCountry()).isEqualTo(legacyOwner.country());
                assertThat(legacyOwnerResponse.addressZipCode()).isEqualTo(legacyOwner.zipcode());
                assertThat(legacyOwnerResponse.phoneNumber1()).isEqualTo(legacyOwner.phoneNumber1());
                assertThat(legacyOwnerResponse.phoneNumber2()).isEqualTo(legacyOwner.phoneNumber2());
                assertThat(legacyOwnerResponse.phoneNumberInternational()).isEqualTo(legacyOwner.phoneNumberInternational());
                assertThat(legacyOwnerResponse.email()).isEqualTo(legacyOwner.email());
                assertThat(legacyOwnerResponse.registrations().size()).isEqualTo(1);
                assertWith(legacyOwnerResponse.registrations().getFirst(), registrationResponse -> {
                    assertThat(registrationResponse.id()).isEqualTo(registrationDto.id());
                    assertThat(registrationResponse.businessId()).isEqualTo(registrationDto.businessId());
                    assertThat(registrationResponse.shabSequenceNumber()).isEqualTo(registrationDto.shabSequenceNumber());
                    assertThat(registrationResponse.registeredOn()).isEqualTo(registrationDto.registeredOn());
                    assertThat(registrationResponse.status().name()).isEqualTo(registrationDto.status());
                    assertThat(registrationResponse.type().name()).isEqualTo(registrationDto.type());
                    assertThat(registrationResponse.subType().getName()).isEqualTo(registrationDto.subType());
                });
            });
        });
    }

    @ParameterizedTest
    @EnumSource(LicenceType.class)
    @EnumSource(MarkType.class)
    void whenValidSubTypeGiven_thenMappedToEnum(final RegistrationDetailType value) {
        assertThat(unmatchedLegacyOwnersRequestDtoMapper.map(value.getName()))
                .isEqualTo(value);
    }

    @Test
    void whenInValidSubTypeGiven_thenIllegalArgumentExceptionThrown() {
        assertThatThrownBy(() -> unmatchedLegacyOwnersRequestDtoMapper.map("unknown_subtype"))
                .isInstanceOf(IllegalArgumentException.class);
    }

}