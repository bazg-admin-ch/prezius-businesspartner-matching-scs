package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.businesspartnermatches;

import ch.admin.bazg.prezius.matchmaking.api.ui.model.UiApiMatchesPostRequest;
import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.MatchBusinessPartnerUseCase;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
interface MatchBusinessPartnerUseCaseInputMapper {

    MatchBusinessPartnerUseCase.Input toInput(UiApiMatchesPostRequest request);

}
