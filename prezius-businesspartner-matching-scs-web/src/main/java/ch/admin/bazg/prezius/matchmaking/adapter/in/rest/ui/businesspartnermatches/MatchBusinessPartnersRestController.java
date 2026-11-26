package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.businesspartnermatches;

import ch.admin.bazg.prezius.matchmaking.api.ui.api.PostBusinessPartnerMatchesUiApiApi;
import ch.admin.bazg.prezius.matchmaking.api.ui.model.UiApiMatchesPostRequest;
import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.MatchBusinessPartnerUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
class MatchBusinessPartnersRestController implements PostBusinessPartnerMatchesUiApiApi {

    private final MatchBusinessPartnerUseCaseInputMapper mapper;
    private final MatchBusinessPartnerUseCase matchBusinessPartnerUseCase;

    @Override
    @PreAuthorize("hasRoleForAllPartners('bpmatching', 'update')")
    public ResponseEntity<Void> uiApiMatchesPost(final UiApiMatchesPostRequest uiApiMatchingsPostRequest) {
        matchBusinessPartnerUseCase.process(mapper.toInput(uiApiMatchingsPostRequest));
        return ResponseEntity.ok().build();
    }
}
