package ch.admin.bazg.prezius.matchmaking.adapter.out.rest.datahub;

import javax.annotation.Nullable;
import java.util.List;

record DatahubBusinessPartnerRestDto(
        String id,
        String businessPartnerType,
        @Nullable
        PersonRestDto person,
        @Nullable
        CompanyRestDto company,
        AddressRestDto address,
        @Nullable
        String phoneNumber,
        @Nullable
        String email,
        @Nullable
        List<RoleRestDto> roles
){}
