package ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.UUID;

@Validated
public interface MatchBusinessPartnerUseCase {

    void process(@NotNull Input input);

    record Input(@Valid @NotEmpty List<UUID> legacyOwnerIds, @NotBlank String businessPartnerId) {}
}
