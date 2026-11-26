package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.search;

import ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.search.qdfilterv2.QdFilterV2;
import ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.search.qdfilterv2.StringToQdFilterV2Converter;
import ch.admin.bazg.prezius.matchmaking.api.ui.api.GetBusinessPartnersUiApiApi;
import ch.admin.bazg.prezius.matchmaking.api.ui.model.GetBusinessPartnersPageResponseDto;
import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.SearchBusinessPartnersUseCase;
import ch.admin.bazg.prezius.matchmaking.application.ports.input.BusinessPartnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
class SearchBusinessPartnersSearchController implements GetBusinessPartnersUiApiApi {

    private final SearchBusinessPartnersUseCase searchBusinessPartnersUseCase;
    private final StringToQdFilterV2Converter stringToQdFilterV2Converter;
    private final BusinessPartnerResponseDtoMapper businessPartnerResponseDtoMapper;

    @Override
    @PreAuthorize("hasRoleForAllPartners('bpmatching', 'read')")
    public ResponseEntity<GetBusinessPartnersPageResponseDto> uiApiBusinesspartnersGet(@NotNull @Min(0L) @Valid final Integer pageIndex,
                                                                                       @NotNull @Min(1L) @Max(100L) @Valid final Integer pageSize,
                                                                                       @Valid final String filter) {
        final QdFilterV2 qdFilter = stringToQdFilterV2Converter.convert(filter);
        final Page<BusinessPartner> resultPage = searchBusinessPartnersUseCase.search(buildInput(qdFilter, pageIndex, pageSize));
        return ResponseEntity.ok(businessPartnerResponseDtoMapper.toResponseDto(resultPage));
    }

    private BusinessPartnerSearchCriteria buildInput(final QdFilterV2 qdFilter, final int pageIndex, final int pageSize) {
        final var inputBuilder = BusinessPartnerSearchCriteria.builder();

        if (qdFilter != null && qdFilter.getCategories() != null) {
            this.addParamsToInputBuilder(inputBuilder, qdFilter);
        }

        return inputBuilder
                .pageIndex(pageIndex)
                .pageSize(pageSize)
                .build();
    }

    private void addParamsToInputBuilder(final BusinessPartnerSearchCriteria.BusinessPartnerSearchCriteriaBuilder searchCriteriaBuilder, final QdFilterV2 qdFilter) {
        qdFilter.getCategories().forEach(filterCategory -> {
            final String category = filterCategory.getCategory();
            final List<String> items = filterCategory.getItems();

            if (items == null || items.isEmpty()) {
                return; // Skip categories with no items
            }

            switch (category) {
                case "name" -> {
                    final var name = items.getFirst();
                    searchCriteriaBuilder.nameFilter(name);
                }
                case "street" -> {
                    final var street = items.getFirst();
                    searchCriteriaBuilder.streetFilter(street);
                }
                case "city" -> {
                    final var city = items.getFirst();
                    searchCriteriaBuilder.cityFilter(city);
                }
                case "country" -> {
                    final var country = items.getFirst();
                    searchCriteriaBuilder.countryFilter(country);
                }
                case "id" -> {
                    final var id = items.getFirst();
                    searchCriteriaBuilder.idFilter(id);
                }
                default -> throw new IllegalArgumentException("Unexpected filter category: " + category);
            }
        });
    }
}
