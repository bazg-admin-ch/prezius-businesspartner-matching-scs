package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.search;

import ch.admin.bazg.prezius.matchmaking.api.ui.model.BusinessPartnerItemDto;
import ch.admin.bazg.prezius.matchmaking.api.ui.model.GetBusinessPartnersPageResponseDto;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

import java.util.List;

@Mapper(componentModel = "spring")
interface BusinessPartnerResponseDtoMapper {

    @Mapping(source = "size", target = "pageSize")
    @Mapping(source = "number", target = "pageNumber")
    GetBusinessPartnersPageResponseDto toResponseDto(Page<BusinessPartner> businessPartnerPage);

    @Mapping(source = "addressCity", target = "city")
    @Mapping(source = "addressCountry", target = "country")
    @Mapping(source = "addressZipCode", target = "zipCode")
    BusinessPartnerItemDto toItemDto(BusinessPartner businessPartner);

    List<BusinessPartnerItemDto> toDtoList(Page<BusinessPartner> businessPartnerPage);
}