package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.businesspartnermatches;

import ch.admin.bazg.prezius.matchmaking.api.ui.model.UiApiMatchesPostRequest;
import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.MatchBusinessPartnerUseCase;
import ch.admin.bazg.prezius.matchmaking.common.ITBase;
import ch.admin.bit.jeap.security.resource.semanticAuthentication.SemanticApplicationRole;
import ch.admin.bit.jeap.security.resource.token.JeapAuthenticationToken;
import ch.admin.bit.jeap.security.test.resource.JeapAuthenticationTestTokenBuilder;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
class MatchBusinessPartnersRestControllerIT extends ITBase {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private MatchBusinessPartnerUseCase matchBusinessPartnerUseCase;

    @Test
    void whenRequestIsValid_thenCallUseCase() {
        final UiApiMatchesPostRequest request = new UiApiMatchesPostRequest();
        request.setLegacyOwnerIds(List.of("9c38daee-b8d2-415c-b65e-a02b1fc5a86a", "98608357-9823-4dcc-b8cb-447289fca03b"));
        request.setBusinessPartnerId("BP123");


        assertDoesNotThrow(() -> {
            mockMvc.perform(post("/ui-api/matches").with(authentication(validAuthentication()))
                                                   .contentType(MediaType.APPLICATION_JSON)
                                                   .content(objectMapper.writeValueAsString(request)))
                   .andExpect(status().isOk());
        });

        final var expectedInput = new MatchBusinessPartnerUseCase.Input(request.getLegacyOwnerIds()
                                                                               .stream().map(UUID::fromString)
                                                                               .toList(),
                                                                        request.getBusinessPartnerId());
        verify(matchBusinessPartnerUseCase).process(expectedInput);
    }

    @Test
    void whenRequestIsInvalid_thenDoNothing() {
        final UiApiMatchesPostRequest request = new UiApiMatchesPostRequest();
        request.setLegacyOwnerIds(List.of("1", "2"));
        request.setBusinessPartnerId("BP123");

        assertDoesNotThrow(() -> {
            mockMvc.perform(post("/ui-api/matches").with(authentication(invalidAuthentication()))
                                                   .contentType(MediaType.APPLICATION_JSON)
                                                   .content(objectMapper.writeValueAsString(request)))
                   .andExpect(status().isForbidden());
        });
        verify(matchBusinessPartnerUseCase, never()).process(any());
    }

    private JeapAuthenticationToken validAuthentication() {
        final var role = SemanticApplicationRole.builder().system("prezius").resource("bpmatching").operation("update").build();
        return JeapAuthenticationTestTokenBuilder.create().withUserRoles(role).build();
    }

    private JeapAuthenticationToken invalidAuthentication() {
        final var role = SemanticApplicationRole.builder().system("prezius").resource("bpmatching").operation("read").build();
        return JeapAuthenticationTestTokenBuilder.create().withUserRoles(role).build();
    }

}