package edu.sst.independentmakersmarketplace.dto;

import jakarta.validation.constraints.*;
import java.util.Set;

/** Owner is fixed at creation, so it is not part of the editable state. */
public record ProductReplaceRequest(
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Size(max = 2000) String description,
        @NotNull Set<@NotBlank @Size(max = 100) String> tags) {
}
