package edu.sst.independentmakersmarketplace.dto;

import java.util.Set;

public record SellerProfileResponse(Long id, String shopName, String contactEmail, String description, Set<String> categories) {
}
