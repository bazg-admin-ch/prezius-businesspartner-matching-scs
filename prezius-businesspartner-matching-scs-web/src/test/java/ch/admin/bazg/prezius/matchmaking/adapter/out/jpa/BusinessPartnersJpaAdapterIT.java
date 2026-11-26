package ch.admin.bazg.prezius.matchmaking.adapter.out.jpa;

import ch.admin.bazg.prezius.matchmaking.application.ports.input.BusinessPartnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.common.ITBase;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartnerGenerator;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@RequiredArgsConstructor(onConstructor_ = @Autowired)
class BusinessPartnersJpaAdapterIT extends ITBase {

    private static final String EXISTING_BP_ID = "21304539408";
    private static final String EXISTING_BP_NAME = "Partnerro di Businesso";

    private final BusinessPartnersJpaAdapter adapterUnderTest;

    @BeforeEach
    void setUp() {
        businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(EXISTING_BP_ID).name(EXISTING_BP_NAME)));
    }

    @Test
    void store_whenCalledWithNewBp_thenBpStored() {
        final var newBusinessPartner = BusinessPartnerGenerator.generate(bp -> bp.id("18275231"));
        adapterUnderTest.store(newBusinessPartner);
        assertThat(businessPartnerRepository.findById(newBusinessPartner.getId())).isNotEmpty();
    }

    @Test
    void storeAll_whenCalledWithNewBps_thenBpsStored() {
        final var newBusinessPartner1 = BusinessPartnerGenerator.generate(bp -> bp.id("714566"));
        final var newBusinessPartner2 = BusinessPartnerGenerator.generate(bp -> bp.id("2573435"));

        //when
        adapterUnderTest.storeAll(List.of(newBusinessPartner1, newBusinessPartner2));

        // then
        assertThat(businessPartnerRepository.findById(newBusinessPartner1.getId())).isNotEmpty();
        assertThat(businessPartnerRepository.findById(newBusinessPartner2.getId())).isNotEmpty();

    }

    @Test
    void search_whenNameFilterIsSet_thenReturnRightResults() {
        final var businessPartnerFullName = businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).name("The Rolex 123")));
        final var businessPartnerPartName = businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).name("ROLEX")));
        businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).name("Rollex")));
        final var searchCriteria = BusinessPartnerSearchCriteria.builder().nameFilter("Rolex").pageIndex(0).pageSize(20).build();

        final var results = adapterUnderTest.search(searchCriteria);

        assertThat(results)
                .hasSize(2)
                .map(BusinessPartner::getId)
                .containsExactlyInAnyOrder(businessPartnerFullName.getId(), businessPartnerPartName.getId());
    }

    @Test
    void search_whenStreetFilterIsSet_thenReturnRightResults() {
        final var businessPartnerFullName = businessPartnerRepository.save(
                BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).addressStreet("Taubenstrasse 16a")));
        final var businessPartnerPartName = businessPartnerRepository.save(
                BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).addressStreet("TAUBENstrasse")));
        businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).addressStreet("Taubenstr. 16")));
        final var searchCriteria = BusinessPartnerSearchCriteria.builder().streetFilter("Taubenstrasse").pageIndex(0).pageSize(20).build();

        final var results = adapterUnderTest.search(searchCriteria);

        assertThat(results)
                .hasSize(2)
                .map(BusinessPartner::getId)
                .containsExactlyInAnyOrder(businessPartnerFullName.getId(), businessPartnerPartName.getId());
    }

    @Test
    void search_whenCityFilterIsSet_thenReturnRightResults() {
        final var businessPartnerFullName = businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).addressCity("Bern New")));
        final var businessPartnerPartName = businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).addressCity("BERN")));
        businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).addressCity("Beerrn")));
        final var searchCriteria = BusinessPartnerSearchCriteria.builder().cityFilter("Bern").pageIndex(0).pageSize(20).build();

        final var results = adapterUnderTest.search(searchCriteria);

        assertThat(results)
                .hasSize(2)
                .map(BusinessPartner::getId)
                .containsExactlyInAnyOrder(businessPartnerFullName.getId(), businessPartnerPartName.getId());
    }

    @Test
    void search_whenCountryFilterIsSet_thenReturnRightResults() {
        final var businessPartnerFullName = businessPartnerRepository.save(
                BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).addressCountry("Switzerland")));
        final var businessPartnerPartName = businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).addressCountry("Switzer")));
        businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).addressCountry("SWISS")));
        final var searchCriteria = BusinessPartnerSearchCriteria.builder().countryFilter("Switzer").pageIndex(0).pageSize(20).build();

        final var results = adapterUnderTest.search(searchCriteria);

        assertThat(results)
                .hasSize(2)
                .map(BusinessPartner::getId)
                .containsExactlyInAnyOrder(businessPartnerFullName.getId(), businessPartnerPartName.getId());
    }

    @Test
    void search_whenIdFilterIsSet_thenReturnSingleRightResult() {
        final var businessPartnerToBeFound = businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString())));
        final var businessPartnerToNotBeFound = businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString())));
        businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id(UUID.randomUUID().toString()).addressCountry("SWISS")));
        final var searchCriteria = BusinessPartnerSearchCriteria.builder().idFilter(businessPartnerToBeFound.getId()).pageIndex(0).pageSize(20).build();

        final var results = adapterUnderTest.search(searchCriteria);

        assertThat(results)
                .hasSize(1)
                .map(BusinessPartner::getId)
                .containsExactlyInAnyOrder(businessPartnerToBeFound.getId())
                .doesNotContain(businessPartnerToNotBeFound.getId());
    }

    @Test
    void search_whenNoSearchFilterAndPageOneIsSet_thenReturnRightPage() {
        businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id("01")));
        businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id("02")));
        final var businessPartner3 = businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id("03")));
        final var businessPartner4 = businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id("04")));
        businessPartnerRepository.save(BusinessPartnerGenerator.generate(bp -> bp.id("05")));
        final var searchCriteria = BusinessPartnerSearchCriteria.builder().pageIndex(1).pageSize(2).build();

        final var results = adapterUnderTest.search(searchCriteria);

        assertThat(results.getTotalElements()).isEqualTo(6); // one exists via flyway
        assertThat(results.getTotalPages()).isEqualTo(3);
        assertThat(results)
                .hasSize(2)
                .map(BusinessPartner::getId)
                .containsExactlyInAnyOrder(businessPartner3.getId(), businessPartner4.getId());
    }

}
