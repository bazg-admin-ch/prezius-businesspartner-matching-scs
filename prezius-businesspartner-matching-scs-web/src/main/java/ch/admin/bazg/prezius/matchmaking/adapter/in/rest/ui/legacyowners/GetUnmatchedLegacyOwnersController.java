package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.legacyowners;

import ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.search.qdfilterv2.QdFilterV2;
import ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.search.qdfilterv2.StringToQdFilterV2Converter;
import ch.admin.bazg.prezius.matchmaking.api.ui.api.GetUnmatchedLegacyOwnersUiApiApi;
import ch.admin.bazg.prezius.matchmaking.api.ui.model.GetUnmatchedLegacyOwnersResponseDto;
import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.GetUnmatchedLegacyOwnersUseCase;
import ch.admin.bazg.prezius.matchmaking.application.ports.input.UnmatchedLegacyOwnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.PagedUnmatchedLegacyOwners;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
class GetUnmatchedLegacyOwnersController implements GetUnmatchedLegacyOwnersUiApiApi {

    private final StringToQdFilterV2Converter stringToQdFilterV2Converter;
    private final GetUnmatchedLegacyOwnersUseCase getUnmatchedLegacyOwnersUseCase;
    private final UnmatchedLegacyOwnersResponseDtoMapper unmatchedLegacyOwnersResponseDtoMapper;

    @Override
    @PreAuthorize("hasRole('bpmatching', 'read')")
    public ResponseEntity<GetUnmatchedLegacyOwnersResponseDto> uiApiLegacyOwnersUnmatchedGet(
            final Integer pageIndex,
            final Integer pageSize,
            final String filter) {
        final QdFilterV2 qdFilter = stringToQdFilterV2Converter.convert(filter);
        final UnmatchedLegacyOwnerSearchCriteria searchCriteria = buildInput(qdFilter, pageIndex, pageSize);
        final PagedUnmatchedLegacyOwners resultPage = getUnmatchedLegacyOwnersUseCase.search(searchCriteria);
        return ResponseEntity.ok(unmatchedLegacyOwnersResponseDtoMapper.toResponseDto(resultPage));
    }

    private UnmatchedLegacyOwnerSearchCriteria buildInput(final QdFilterV2 qdFilter, final int pageIndex, final int pageSize) {
        final var inputBuilder = UnmatchedLegacyOwnerSearchCriteria.builder();

        if (qdFilter != null) {
            addParamsToInputBuilder(inputBuilder, qdFilter);
        }

        return inputBuilder
                .pageIndex(pageIndex)
                .pageSize(pageSize)
                .build();
    }

    private void addParamsToInputBuilder(final UnmatchedLegacyOwnerSearchCriteria.UnmatchedLegacyOwnerSearchCriteriaBuilder searchCriteriaBuilder, final QdFilterV2 qdFilter) {
        qdFilter.getCategories().forEach(filterCategory -> {
            final String category = filterCategory.getCategory();
            final List<String> items = filterCategory.getItems();

            if (items.isEmpty()) {
                return; // Skip categories with no items
            }

            switch (category) {
                case "name" -> {
                    final String name = items.getFirst();
                    searchCriteriaBuilder.nameFilter(name);
                }
                case "addressStreet" -> {
                    final String street = items.getFirst();
                    searchCriteriaBuilder.addressStreetFilter(street);
                }
                case "city" -> {
                    final String city = items.getFirst();
                    searchCriteriaBuilder.cityFilter(city);
                }
                case "country" -> {
                    final String country = items.getFirst();
                    searchCriteriaBuilder.countryFilter(country);
                }
                case "number" -> {
                    final String number = items.getFirst();
                    searchCriteriaBuilder.numberFilter(number);
                }
                default -> throw new IllegalArgumentException("Unexpected filter category: " + category);
            }
        });
    }
}
