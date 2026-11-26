package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.search;

import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartnerGenerator;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class BusinessPartnerResponseDtoMapperTest {

    private final BusinessPartnerResponseDtoMapper mapper = new BusinessPartnerResponseDtoMapperImpl();

    @Test
    void shouldMapBusinessPartnerPageToResponseDto() {
        final var id = UUID.randomUUID().toString();
        final var name = "name2";
        final var street = "street6";
        final var city = "city2";
        final var country = "country3";
        final var zipCode = "3014";
        final var phoneNumber = "123456789";
        final var email = "test@bit.ch";
        final var businessPartner = BusinessPartnerGenerator.generate(
                b -> b
                        .id(id)
                        .name(name)
                        .addressStreet(street)
                        .addressCity(city)
                        .addressCountry(country)
                        .addressZipCode(zipCode)
                        .phoneNumber(phoneNumber)
                        .email(email));
        final var pageNumber = 3;
        final var pageSize = 10;
        final Page<BusinessPartner> businessPartnerPage = new PageImpl<>(List.of(businessPartner), PageRequest.of(pageNumber, pageSize), 99);

        final var mappedResponse = mapper.toResponseDto(businessPartnerPage);

        assertThat(mappedResponse.getTotalElements()).isEqualTo((int) businessPartnerPage.getTotalElements());
        assertThat(mappedResponse.getTotalPages()).isEqualTo(businessPartnerPage.getTotalPages());
        assertThat(mappedResponse.getPageSize()).isEqualTo(pageSize);
        assertThat(mappedResponse.getPageNumber()).isEqualTo(pageNumber);
        assertThat(mappedResponse.getContent()).hasSize(1);
        final var firstItem = mappedResponse.getContent().getFirst();
        assertThat(firstItem.getId()).isEqualTo(id);
        assertThat(firstItem.getName()).isEqualTo(name);
        assertThat(firstItem.getAddressStreet()).isEqualTo(street);
        assertThat(firstItem.getCity()).isEqualTo(city);
        assertThat(firstItem.getCountry()).isEqualTo(country);
        assertThat(firstItem.getZipCode()).isEqualTo(zipCode);
        assertThat(firstItem.getPhoneNumber()).isEqualTo(phoneNumber);
        assertThat(firstItem.getEmail()).isEqualTo(email);
    }
}