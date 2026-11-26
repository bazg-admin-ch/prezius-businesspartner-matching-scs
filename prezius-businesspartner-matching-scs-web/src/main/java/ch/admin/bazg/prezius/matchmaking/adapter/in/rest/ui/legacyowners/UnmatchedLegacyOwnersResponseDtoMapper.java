package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.legacyowners;

import ch.admin.bazg.prezius.common.domain.register.RegistrationDetailType;
import ch.admin.bazg.prezius.matchmaking.api.ui.model.GetUnmatchedLegacyOwnersResponseDto;
import ch.admin.bazg.prezius.matchmaking.api.ui.model.LegacyOwnerDto;
import ch.admin.bazg.prezius.matchmaking.api.ui.model.RegistrationDto;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.LegacyOwner;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.PagedUnmatchedLegacyOwners;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
interface UnmatchedLegacyOwnersResponseDtoMapper {

    GetUnmatchedLegacyOwnersResponseDto toResponseDto(PagedUnmatchedLegacyOwners pagedUnmatchedLegacyOwners);

    @Mapping(source = "addressCity", target = "city")
    @Mapping(source = "addressCountry", target = "country")
    @Mapping(source = "addressZipCode", target = "zipCode")
    LegacyOwnerDto toOwnerDto(LegacyOwner legacyOwner);

    default RegistrationDto.SubTypeEnum toSubType(final RegistrationDetailType registrationDetailType) {
        return RegistrationDto.SubTypeEnum.fromValue(registrationDetailType.getName());
    }

}
