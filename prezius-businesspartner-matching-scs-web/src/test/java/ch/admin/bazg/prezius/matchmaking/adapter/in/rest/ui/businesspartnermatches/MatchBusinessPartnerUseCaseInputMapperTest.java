package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.businesspartnermatches;

import ch.admin.bazg.prezius.matchmaking.api.ui.model.UiApiMatchesPostRequest;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class MatchBusinessPartnerUseCaseInputMapperTest {

    private final MatchBusinessPartnerUseCaseInputMapper mapper = new MatchBusinessPartnerUseCaseInputMapperImpl();

    @Test
    void toInput_whenRequestIsValid_thenReturnInput() {
        final UiApiMatchesPostRequest dto = new UiApiMatchesPostRequest();
        final String legacyOwnerId1 = "942eafdb-b11c-4fc4-9141-a720a34675c8";
        final String legacyOwnerId2 = "dd9c0436-aa3f-4c6c-a167-08f91fe0c2cf";
        dto.setLegacyOwnerIds(List.of(legacyOwnerId1, legacyOwnerId2));
        dto.setBusinessPartnerId("BP-456");

        final var input = mapper.toInput(dto);

        assertThat(input.legacyOwnerIds()).containsExactly(UUID.fromString(legacyOwnerId1), UUID.fromString(legacyOwnerId2));
        assertThat(input.businessPartnerId()).isEqualTo("BP-456");
    }
}
