package ch.admin.bazg.prezius.matchmaking.adapter.out.rest.legacyowners;

import ch.admin.bazg.prezius.matchmaking.application.ports.input.UnmatchedLegacyOwnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.application.ports.out.external.GetUnmatchedLegacyOwnersPort;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.PagedUnmatchedLegacyOwners;
import lombok.RequiredArgsConstructor;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Optional;

@Component
@RequiredArgsConstructor
class GetUnmatchedLegacyOwnersAdapter implements GetUnmatchedLegacyOwnersPort {

    private final RestClient unmatchedLegacyOwnersRestClient;
    private final UnmatchedLegacyOwnersRequestDtoMapper unmatchedLegacyOwnersRequestDtoMapper;

    @Override
    @Retryable
    public PagedUnmatchedLegacyOwners search(final UnmatchedLegacyOwnerSearchCriteria searchCriteria) {
        final PagedUnmatchedLegacyOwnersDto response =
                unmatchedLegacyOwnersRestClient.get()
                                               .uri(uriBuilder -> uriBuilder
                                                       .queryParamIfPresent("name", Optional.ofNullable(searchCriteria.nameFilter()))
                                                       .queryParamIfPresent("addressStreet", Optional.ofNullable(searchCriteria.addressStreetFilter()))
                                                       .queryParamIfPresent("city", Optional.ofNullable(searchCriteria.cityFilter()))
                                                       .queryParamIfPresent("country", Optional.ofNullable(searchCriteria.countryFilter()))
                                                       .queryParamIfPresent("number", Optional.ofNullable(searchCriteria.numberFilter()))
                                                       .queryParam("pageIndex", searchCriteria.pageIndex())
                                                       .queryParam("pageSize", searchCriteria.pageSize())
                                                       .build()
                                                   )
                                               .retrieve()
                                               .body(PagedUnmatchedLegacyOwnersDto.class);
        return unmatchedLegacyOwnersRequestDtoMapper.toInternalModel(response);
    }
}
