package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.legacyowners;

import ch.admin.bazg.prezius.common.domain.register.LicenceType;
import ch.admin.bazg.prezius.common.domain.register.MarkType;
import ch.admin.bazg.prezius.common.domain.register.RegistrationDetailType;
import ch.admin.bazg.prezius.common.domain.register.RegistrationType;
import ch.admin.bazg.prezius.matchmaking.api.ui.model.RegistrationDto;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.LegacyOwner;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.PagedUnmatchedLegacyOwners;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.Registration;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.RegistrationStatus;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertWith;

class UnmatchedLegacyOwnersResponseDtoMapperTest {

    UnmatchedLegacyOwnersResponseDtoMapper unmatchedLegacyOwnersResponseDtoMapper = new UnmatchedLegacyOwnersResponseDtoMapperImpl();

    @Test
    void shouldMapAllProperties() {
        final int totalCount = 12;
        final int pageIndex = 13;
        final int pageSize = 14;
        final List<LegacyOwner> items = new ArrayList<>();
        final LegacyOwner legacyOwner = LegacyOwner.builder()
                                                   .id(UUID.randomUUID())
                                                   .name("name")
                                                   .addressStreet1("addressStreet1")
                                                   .addressStreet2("addressStreet2")
                                                   .addressStreet3("addressStreet3")
                                                   .addressCity("addressCity")
                                                   .addressCountry("addressCountry")
                                                   .addressZipCode("addressZipCode")
                                                   .phoneNumber1("phoneNumber1")
                                                   .phoneNumber2("phoneNumber2")
                                                   .phoneNumberInternational("phoneNumberInternational")
                                                   .email("email")
                                                   .registrations(new ArrayList<>())
                                                   .build();
        items.add(legacyOwner);
        final Registration registration = Registration.builder()
                                                      .id(UUID.randomUUID())
                                                      .shabSequenceNumber(123L)
                                                      .businessId("businessId")
                                                      .registeredOn(LocalDate.now())
                                                      .status(RegistrationStatus.ACTIVE)
                                                      .type(RegistrationType.AGREEMENT)
                                                      .subType(LicenceType.ASSAYER_LICENCE)
                                                      .build();
        legacyOwner.registrations().add(registration);
        final PagedUnmatchedLegacyOwners pagedUnmatchedLegacyOwners = PagedUnmatchedLegacyOwners.builder()
                                                                                                .totalCount(totalCount)
                                                                                                .pageIndex(pageIndex)
                                                                                                .pageSize(pageSize)
                                                                                                .items(items)
                                                                                                .build();
        assertWith(unmatchedLegacyOwnersResponseDtoMapper.toResponseDto(pagedUnmatchedLegacyOwners), responseDto -> {
            assertThat(responseDto.getTotalCount()).isEqualTo(totalCount);
            assertThat(responseDto.getPageIndex()).isEqualTo(pageIndex);
            assertThat(responseDto.getPageSize()).isEqualTo(pageSize);
            assertThat(responseDto.getItems()).hasSize(1);
            assertThat(responseDto.getItems()).hasSize(items.size());
            assertWith(responseDto.getItems().getFirst(), legacyOwnerDto -> {
                assertThat(legacyOwnerDto.getId()).isEqualTo(legacyOwner.id());
                assertThat(legacyOwnerDto.getName()).isEqualTo(legacyOwner.name());
                assertThat(legacyOwnerDto.getAddressStreet1()).isEqualTo(legacyOwner.addressStreet1());
                assertThat(legacyOwnerDto.getAddressStreet2()).isEqualTo(legacyOwner.addressStreet2());
                assertThat(legacyOwnerDto.getAddressStreet3()).isEqualTo(legacyOwner.addressStreet3());
                assertThat(legacyOwnerDto.getCity()).isEqualTo(legacyOwner.addressCity());
                assertThat(legacyOwnerDto.getCountry()).isEqualTo(legacyOwner.addressCountry());
                assertThat(legacyOwnerDto.getZipCode()).isEqualTo(legacyOwner.addressZipCode());
                assertThat(legacyOwnerDto.getPhoneNumber1()).isEqualTo(legacyOwner.phoneNumber1());
                assertThat(legacyOwnerDto.getPhoneNumber2()).isEqualTo(legacyOwner.phoneNumber2());
                assertThat(legacyOwnerDto.getPhoneNumberInternational()).isEqualTo(legacyOwner.phoneNumberInternational());
                assertThat(legacyOwnerDto.getEmail()).isEqualTo(legacyOwner.email());
                assertThat(legacyOwnerDto.getRegistrations().size()).isEqualTo(1);
                assertThat(legacyOwnerDto.getRegistrations().size()).isEqualTo(legacyOwner.registrations().size());
                assertWith(legacyOwnerDto.getRegistrations().getFirst(), registrationDto -> {
                    assertThat(registrationDto.getId()).isEqualTo(registration.id());
                    assertThat(registrationDto.getBusinessId()).isEqualTo(registration.businessId());
                    assertThat(registrationDto.getShabSequenceNumber().longValue()).isEqualTo(registration.shabSequenceNumber());
                    assertThat(registrationDto.getType().getValue()).isEqualTo(registration.type().name());
                    assertThat(registrationDto.getSubType().getValue()).isEqualTo(registration.subType().getName());
                    assertThat(registrationDto.getRegisteredOn()).isEqualTo(registration.registeredOn());
                    assertThat(registrationDto.getStatus().getValue()).isEqualTo(registration.status().name());
                });
            });
        });
    }

    @ParameterizedTest
    @EnumSource(LicenceType.class)
    @EnumSource(MarkType.class)
    void canMapAllSubtypes(final RegistrationDetailType value) {
        final RegistrationDto.SubTypeEnum mappedSubType = unmatchedLegacyOwnersResponseDtoMapper.toSubType(value);

        assertThat(mappedSubType.getValue()).isEqualTo(value.getName());
    }
}