package ch.admin.bazg.prezius.matchmaking.adapter.out.rest.datahub;

import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.Optional;

@Mapper(componentModel = "spring")
abstract class DatahubBusinessPartnerRestDtoMapper {

    private static final String BP_PERSON_TYPE = "1";
    private static final String BP_COMPANY_TYPE = "2";

    @Mapping(source = "dto", target = "name", qualifiedByName = "toBusinessPartnerName")
    @Mapping(source = "id", target = "id")
    @Mapping(source = "address.street", target = "addressStreet")
    @Mapping(source = "address.number", target = "addressNumber")
    @Mapping(source = "address.zipCode", target = "addressZipCode")
    @Mapping(source = "address.city", target = "addressCity")
    @Mapping(source = "address.country", target = "addressCountry")
    @Mapping(source = "phoneNumber", target = "phoneNumber")
    @Mapping(source = "email", target = "email")
    abstract BusinessPartner toModel(final DatahubBusinessPartnerRestDto dto);

    @Named("toBusinessPartnerName")
    protected String toBusinessPartnerName(final DatahubBusinessPartnerRestDto dto) {
        if (dto.businessPartnerType().equals(BP_PERSON_TYPE)) {
            return toName(dto.person());
        } else if (dto.businessPartnerType().equals(BP_COMPANY_TYPE)) {
            return toName(dto.company());
        } else {
            throw new IllegalStateException("Unsupported business partner type: " + dto.businessPartnerType());
        }
    }

    protected String toName(final CompanyRestDto companyDto) {
        return Optional.ofNullable(companyDto)
                       .map(CompanyRestDto::name)
                       .orElse("");
    }

    protected String toName(final PersonRestDto personDto) {
        return Optional.ofNullable(personDto)
                       .map(dto -> "%s %s".formatted(personDto.firstName(), personDto.lastName()))
                       .orElse("");
    }

}
