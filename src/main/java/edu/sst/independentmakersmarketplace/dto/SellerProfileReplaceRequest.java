package edu.sst.independentmakersmarketplace.dto;

import jakarta.validation.constraints.*;
import java.util.Set;

public record SellerProfileReplaceRequest(
        @NotBlank @Size(max = 255) String shopName,
        @NotBlank @Email @Size(max = 255) String contactEmail,
        @NotBlank @Size(max = 2000) String description,
        @NotNull Set<@NotBlank @Size(max = 100) String> categories) {
}
