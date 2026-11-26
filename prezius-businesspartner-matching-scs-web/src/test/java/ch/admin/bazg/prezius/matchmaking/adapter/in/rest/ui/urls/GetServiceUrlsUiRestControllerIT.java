package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.urls;

import ch.admin.bazg.prezius.matchmaking.common.ITBase;
import ch.admin.bazg.prezius.matchmaking.properties.PreziusServicesUrlProperties;
import ch.admin.bit.jeap.security.resource.semanticAuthentication.SemanticApplicationRole;
import ch.admin.bit.jeap.security.resource.token.JeapAuthenticationToken;
import ch.admin.bit.jeap.security.test.resource.JeapAuthenticationTestTokenBuilder;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
class GetServiceUrlsUiRestControllerIT extends ITBase {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private PreziusServicesUrlProperties preziusServicesUrlProperties;

    private static final String BASE_URL = "/ui-api/service-urls";

    @Test
    void uiApiServiceUrlsGet_whenRequestReceived_thenReturnExpectedServiceUrls() {
        final var expectedResponseBody = """
                {
                  "preziusAnalysisServiceBaseUrl": "http://localhost:4269/prezius-analysis/",
                  "preziusBillingServiceBaseUrl": "http://localhost:4203/prezius-billing/",
                  "preziusReportingServiceBaseUrl": "http://localhost:4206/prezius-reporting/",
                  "preziusApplicationServiceBaseUrl": "http://localhost:4297/prezius-application/",
                  "preziusRegisterServiceBaseUrl": "http://localhost:4290/prezius-register",
                  "preziusOrderServiceBaseUrl": "http://localhost:4200/prezius-order/",
                  "preziusAuditServiceBaseUrl": "http://localhost:4265/prezius-audit/"
                }
                """;

        assertDoesNotThrow(() -> {
            mockMvc.perform(get(BASE_URL).with(authentication(validAuthentication())))
                    .andExpect(status().isOk())
                    .andExpect(content().json(expectedResponseBody))
                    .andReturn().getResponse();
        });
    }

    private JeapAuthenticationToken validAuthentication() {
        final var role = SemanticApplicationRole.builder().system("prezius").resource("bpmatching").operation("read").build();
        return JeapAuthenticationTestTokenBuilder.create().withUserRoles(role).build();
    }
}