package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.urls;

import ch.admin.bazg.prezius.matchmaking.properties.PreziusServicesUrlProperties;
import ch.admin.bazg.prezius.matchmaking.api.ui.api.ServiceUrlsUiApiApi;
import ch.admin.bazg.prezius.matchmaking.api.ui.model.ServiceUrlsResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
class GetServiceUrlsUiRestController implements ServiceUrlsUiApiApi {
    private final PreziusServicesUrlProperties preziusServicesUrlProperties;

    @Override
    @PreAuthorize("hasRoleForAllPartners('bpmatching', 'read')")
    public ResponseEntity<ServiceUrlsResponseDto> uiApiServiceUrlsGet() {
        final ServiceUrlsResponseDto result = ServiceUrlsResponseDto.builder()
                                                                    .preziusAnalysisServiceBaseUrl(preziusServicesUrlProperties.analysisServiceRootUrl().toString())
                                                                    .preziusBillingServiceBaseUrl(preziusServicesUrlProperties.billingServiceRootUrl().toString())
                                                                    .preziusReportingServiceBaseUrl(preziusServicesUrlProperties.reportingServiceRootUrl().toString())
                                                                    .preziusRegisterServiceBaseUrl(preziusServicesUrlProperties.registerServiceRootUrl().toString())
                                                                    .preziusApplicationServiceBaseUrl(preziusServicesUrlProperties.applicationServiceRootUrl().toString())
                                                                    .preziusOrderServiceBaseUrl(preziusServicesUrlProperties.orderServiceRootUrl().toString())
                                                                    .preziusAuditServiceBaseUrl(preziusServicesUrlProperties.auditServiceRootUrl().toString())
                                                                    .build();
        return ResponseEntity.ok(result);
    }
}