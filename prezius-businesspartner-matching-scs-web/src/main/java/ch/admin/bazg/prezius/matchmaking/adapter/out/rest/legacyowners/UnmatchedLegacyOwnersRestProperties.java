package ch.admin.bazg.prezius.matchmaking.adapter.out.rest.legacyowners;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties("adapters.legacy-owners")
record UnmatchedLegacyOwnersRestProperties(
        @NotBlank String registrationId,
        @NotBlank @URL(regexp = ".*[^/]") String serviceUrl
) {
}
