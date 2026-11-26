package ch.admin.bazg.prezius.matchmaking.application.implementation.search;

import ch.admin.bazg.prezius.matchmaking.application.ports.input.BusinessPartnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.common.ITBase;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartnerGenerator;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

@RequiredArgsConstructor(onConstructor_ = @Autowired)
class SearchBusinessPartnersHandlerIT extends ITBase {

    private final SearchBusinessPartnersHandler handlerUnderTest;

    @Test
    void whenAllFiltersAreSetAndPageOneRequest_thenReturnPageOne() {
        final var generatedBusinessPartner = BusinessPartnerGenerator.generate(
                b -> b
                        .name("Rolex")
                        .addressStreet("Strasse")
                        .addressCity("Genf")
                        .addressCountry("CH"));
        final var storedBusinessPartner1 = businessPartnerRepository.save(generatedBusinessPartner.toBuilder().id("01").build());
        final var storedBusinessPartner2 = businessPartnerRepository.save(generatedBusinessPartner.toBuilder().id("02").build());
        final var storedBusinessPartner3 = businessPartnerRepository.save(generatedBusinessPartner.toBuilder().id("03").build());

        final var searchCriteria = BusinessPartnerSearchCriteria.builder()
                .nameFilter(generatedBusinessPartner.getName())
                .streetFilter(generatedBusinessPartner.getAddressStreet())
                .cityFilter(generatedBusinessPartner.getAddressCity())
                .countryFilter(generatedBusinessPartner.getAddressCountry())
                .pageIndex(1)
                .pageSize(2)
                .build();

        final var resultPage = handlerUnderTest.search(searchCriteria);

        assertThat(resultPage.getNumber()).isEqualTo(1);
        assertThat(resultPage.getSize()).isEqualTo(2);
        assertThat(resultPage.getTotalPages()).isEqualTo(2);
        assertThat(resultPage.getTotalElements()).isEqualTo(3);
        assertThat(resultPage.getContent())
                .hasSize(1)
                .map(BusinessPartner::getId)
                .containsExactly(storedBusinessPartner3.getId())
                .doesNotContain(storedBusinessPartner1.getId(), storedBusinessPartner2.getId());
    }

}