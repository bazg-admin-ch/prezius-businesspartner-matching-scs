package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.search;

import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.SearchBusinessPartnersUseCase;
import ch.admin.bazg.prezius.matchmaking.application.ports.input.BusinessPartnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.common.ITBase;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartnerGenerator;
import ch.admin.bit.jeap.security.resource.semanticAuthentication.SemanticApplicationRole;
import ch.admin.bit.jeap.security.resource.token.JeapAuthenticationToken;
import ch.admin.bit.jeap.security.test.resource.JeapAuthenticationTestTokenBuilder;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
class SearchBusinessPartnersSearchControllerIT extends ITBase {

    private static final String API_URL = "/ui-api/businesspartners";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SearchBusinessPartnersUseCase searchBusinessPartnersUseCase;

    @Test
    void whenCalledWithoutFilterAndSort_thenUseCaseIsCalledWithRightParameters() {
        mockSearchBusinessPartners("12345", "Rolex");
        assertDoesNotThrow(() -> {
            this.mockMvc.perform(get(API_URL).with(authentication(validAuthentication()))
                                             .param("pageIndex", "3")
                                             .param("pageSize", "5"))
                        .andExpect(status().isOk())
                        .andReturn().getResponse();
        });

        verify(searchBusinessPartnersUseCase).search(BusinessPartnerSearchCriteria.builder()
                                                                                  .pageIndex(3)
                                                                                  .pageSize(5)
                                                                                  .build());
    }

    @Test
    void whenCalledWithFilterAndSort_thenUseCaseIsCalledWithRightParameters() {
        mockSearchBusinessPartners("12345", "Breitling");
        final String expectedResponseBody = """
                {"content":[{"id":"12345","name":"Breitling","addressStreet":"My Street","city":"My city","country":"CH","zipCode":"4444","phoneNumber":"+41 9876554","email":"test@test.ch"}],
                "pageNumber":0,"pageSize":15,"totalElements":1,"totalPages":1
                }
                """;
        final String filter = """
                {
                  "categories": [
                    {"category":"name","items":["Breitling"]},
                    {"category":"street","items":["Taubenstrasse 16"]},
                    {"category":"city","items":["Bern"]},
                    {"category":"country","items":["Switzerland"]},
                    {"category":"id","items":["abc123"]}
                  ]
                }
                """;
        assertDoesNotThrow(() -> {
            this.mockMvc.perform(get(API_URL).with(authentication(validAuthentication()))
                                             .param("filter", filter)
                                             .param("sort", "sort=registeredOn,desc")
                                             .param("pageIndex", "2")
                                             .param("pageSize", "15"))
                        .andExpect(status().isOk())
                        .andExpect(content().json(expectedResponseBody));
        });

        verify(searchBusinessPartnersUseCase).search(BusinessPartnerSearchCriteria
                                                             .builder()
                                                             .nameFilter("Breitling")
                                                             .streetFilter("Taubenstrasse 16")
                                                             .cityFilter("Bern")
                                                             .countryFilter("Switzerland")
                                                             .idFilter("abc123")
                                                             .pageIndex(2)
                                                             .pageSize(15)
                                                             .build());
    }

    @Test
    void whenCalledWithUnknownFilterCategory_thenReturn400() {
        final String filter = """
                {"categories": [{"category":"unknown","items":["Breitling"]}]}
                """;
        assertDoesNotThrow(() -> {
            this.mockMvc.perform(get(API_URL).with(authentication(validAuthentication()))
                                             .param("filter", filter)
                                             .param("pageIndex", "3")
                                             .param("pageSize", "5"))
                        .andExpect(status().isBadRequest());
        });
    }

    @Test
    void whenCalledWithBpRole_thenReturn403() {
        assertDoesNotThrow(() -> {
            this.mockMvc.perform(get(API_URL).with(authentication(bpRole()))
                                             .param("pageIndex", "3")
                                             .param("pageSize", "5"))
                        .andExpect(status().isForbidden());
        });
    }

    @Test
    void whenCalledWithInvalidRole_thenReturn403() {
        assertDoesNotThrow(() -> {
            this.mockMvc.perform(get(API_URL).with(authentication(invalidRole()))
                                             .param("pageIndex", "3")
                                             .param("pageSize", "5"))
                        .andExpect(status().isForbidden());
        });
    }

    @SneakyThrows
    private void mockSearchBusinessPartners(final String id, final String businessPartnerName) {
        final var businessPartner = BusinessPartnerGenerator.generate(
                b -> b
                        .id(id)
                        .name(businessPartnerName)
                        .addressStreet("My Street")
                        .addressCity("My city")
                        .addressCountry("CH")
                        .addressZipCode("4444")
                        .phoneNumber("+41 9876554")
                        .email("test@test.ch"));
        when(searchBusinessPartnersUseCase.search(any())).thenReturn(new PageImpl<>(List.of(businessPartner), PageRequest.of(0, 15), 1));
    }

    private JeapAuthenticationToken validAuthentication() {
        final var role = SemanticApplicationRole.builder().system("prezius").resource("bpmatching").operation("read").build();
        return JeapAuthenticationTestTokenBuilder.create().withUserRoles(role).build();
    }

    private JeapAuthenticationToken bpRole() {
        final var role = SemanticApplicationRole.builder().system("prezius").resource("bpmatching").operation("read").build();
        return JeapAuthenticationTestTokenBuilder.create().withBusinessPartnerRoles("123456789", role).build();
    }

    private JeapAuthenticationToken invalidRole() {
        final var role = SemanticApplicationRole.builder().system("prezius").resource("bpmatching").operation("write").build();
        return JeapAuthenticationTestTokenBuilder.create().withUserRoles(role).build();
    }
}