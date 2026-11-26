package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.legacyowners;

import ch.admin.bazg.prezius.matchmaking.application.ports.input.UnmatchedLegacyOwnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.application.ports.out.external.GetUnmatchedLegacyOwnersPort;
import ch.admin.bazg.prezius.matchmaking.common.ITBase;
import ch.admin.bit.jeap.security.resource.token.JeapAuthenticationToken;
import ch.admin.bit.jeap.security.test.resource.JeapAuthenticationTestTokenBuilder;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertWith;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
class GetUnmatchedLegacyOwnersControllerIT extends ITBase {
    private static final String API_URL = "/ui-api/legacy-owners/unmatched";

    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private GetUnmatchedLegacyOwnersPort getUnmatchedLegacyOwnersPort;
    @Captor
    private ArgumentCaptor<UnmatchedLegacyOwnerSearchCriteria> searchCriteriaArgumentCaptor;

    public static Stream<Arguments> provideAuthentication() {
        return Stream.of(
                Arguments.of(JeapAuthenticationTestTokenBuilder.create().withUserRoles("prezius_@bpmatching").build()),
                Arguments.of(JeapAuthenticationTestTokenBuilder.create().withUserRoles("prezius_@bpmatching_#read").build())
                        );
    }

    @ParameterizedTest
    @MethodSource("provideAuthentication")
    void whenUnmatchedLegacyOwnersRequested_thenCallChainToPortIsExecuted(final JeapAuthenticationToken jeapAuthenticationToken) {
        final String filter = """
                {
                  "categories": [
                    {"category":"name","items":["Breitling"]},
                    {"category":"addressStreet","items":["Taubenstrasse 16"]},
                    {"category":"city","items":["Bern"]},
                    {"category":"number","items":["123A"]},
                    {"category":"country","items":["Switzerland"]}
                  ]
                }
                """;
        assertDoesNotThrow(() -> mockMvc.perform(get(API_URL)
                                                         .param("filter", filter)
                                                         .param("pageIndex", "10")
                                                         .param("pageSize", "20")
                                                         .with(authentication(jeapAuthenticationToken)))
                                        .andExpect(status().isOk()));

        verify(getUnmatchedLegacyOwnersPort).search(searchCriteriaArgumentCaptor.capture());
        assertWith(searchCriteriaArgumentCaptor.getValue(), searchCriteria -> {
            Assertions.assertThat(searchCriteria.nameFilter()).isEqualTo("Breitling");
            Assertions.assertThat(searchCriteria.cityFilter()).isEqualTo("Bern");
            Assertions.assertThat(searchCriteria.countryFilter()).isEqualTo("Switzerland");
            Assertions.assertThat(searchCriteria.addressStreetFilter()).isEqualTo("Taubenstrasse 16");
            Assertions.assertThat(searchCriteria.numberFilter()).isEqualTo("123A");
            Assertions.assertThat(searchCriteria.pageIndex()).isEqualTo(10);
            Assertions.assertThat(searchCriteria.pageSize()).isEqualTo(20);
        });
    }

    @Test
    void whenUnmatchedLegacyOwnersRequestedWithInvalidToken_thenForbidden() {
        assertDoesNotThrow(() -> mockMvc.perform(get(API_URL)
                                                         .param("filter", "")
                                                         .param("pageIndex", "10")
                                                         .param("pageSize", "20")
                                                         .with(authentication(invalidAuthentication())))
                                        .andExpect(status().isForbidden()));
    }

    private JeapAuthenticationToken invalidAuthentication() {
        return JeapAuthenticationTestTokenBuilder.create().withUserRoles("prezius_@bpmatching_#not_read").build();
    }

}