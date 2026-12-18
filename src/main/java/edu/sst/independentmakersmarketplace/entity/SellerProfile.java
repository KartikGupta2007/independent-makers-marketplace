package edu.sst.independentmakersmarketplace.entity;

import jakarta.persistence.*;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;

@Entity
@Table(name = "seller_profile", uniqueConstraints = @UniqueConstraint(name = "uk_seller_email", columnNames = "contact_email"))
public class SellerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String shopName;

    @Column(name = "contact_email", nullable = false)
    private String contactEmail;

    @Column(nullable = false, length = 2000)
    private String description;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "seller_profile_category", joinColumns = @JoinColumn(name = "seller_id"))
    @Column(name = "category", nullable = false)
    private Set<String> categories = new LinkedHashSet<>();

    @OneToMany(mappedBy = "owner")
    private List<Product> products = new ArrayList<>();

    public Long getId() { return id; }
    public String getShopName() { return shopName; }
    public void setShopName(String shopName) { this.shopName = shopName; }
    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Set<String> getCategories() { return categories; }
    public void setCategories(Set<String> categories) { this.categories = new LinkedHashSet<>(categories); }
}
