package ch.admin.bazg.prezius.matchmaking.adapter.out.rest.legacyowners;

import ch.admin.bazg.prezius.common.domain.register.LicenceType;
import ch.admin.bazg.prezius.common.domain.register.MarkType;
import ch.admin.bazg.prezius.common.domain.register.RegistrationDetailType;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.LegacyOwner;
import ch.admin.bazg.prezius.matchmaking.domain.valueobjects.PagedUnmatchedLegacyOwners;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Arrays;
import java.util.stream.Stream;

@Mapper(componentModel = "spring")
interface UnmatchedLegacyOwnersRequestDtoMapper {

    PagedUnmatchedLegacyOwners toInternalModel(PagedUnmatchedLegacyOwnersDto pagedUnmatchedLegacyOwnersDto);

    @Mapping(target = "addressCity", source = "city")
    @Mapping(target = "addressCountry", source = "country")
    @Mapping(target = "addressZipCode", source = "zipcode")
    LegacyOwner toInternalLegacyOwner(UnmatchedLegacyOwnerDto unmatchedLegacyOwnerDto);

    default RegistrationDetailType map(final String value) {
        return Stream.concat(
                             Arrays.stream(LicenceType.values()),
                             Arrays.stream(MarkType.values()))
                     .filter(enumType -> enumType.getName().equals(value))
                     .findFirst()
                     .orElseThrow(() -> new IllegalArgumentException("Unknown registration sub type: " + value));
    }

}
