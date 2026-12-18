package edu.sst.independentmakersmarketplace.dto;

import jakarta.validation.constraints.*;
import java.util.Set;

/** Null or absent field = leave unchanged. A supplied field must be valid. */
public record SellerProfilePatchRequest(
        @Pattern(regexp = ".*\\S.*", message = "must not be blank") @Size(max = 255) String shopName,
        @Pattern(regexp = ".*\\S.*", message = "must not be blank") @Email @Size(max = 255) String contactEmail,
        @Pattern(regexp = ".*\\S.*", message = "must not be blank") @Size(max = 2000) String description,
        Set<@NotBlank @Size(max = 100) String> categories) {
}
