package edu.sst.independentmakersmarketplace.dto;

import jakarta.validation.constraints.*;
import java.util.Set;

public record ProductCreateRequest(
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Size(max = 2000) String description,
        @NotNull Set<@NotBlank @Size(max = 100) String> tags,
        @NotNull @Positive Long ownerId) {
}
