package edu.sst.independentmakersmarketplace.service;

import edu.sst.independentmakersmarketplace.dto.*;
import edu.sst.independentmakersmarketplace.entity.SellerProfile;
import edu.sst.independentmakersmarketplace.repository.SellerProfileRepository;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SellerProfileService {

    private final SellerProfileRepository repository;

    public SellerProfileService(SellerProfileRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public SellerProfileResponse create(SellerProfileCreateRequest req) {
        SellerProfile p = new SellerProfile();
        apply(p, req.shopName(), req.contactEmail(), req.description(), req.categories());
        return save(p);
    }

    @Transactional(readOnly = true)
    public List<SellerProfileResponse> findAll() {
        return repository.findAll().stream().map(SellerProfileService::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public SellerProfileResponse findById(Long id) {
        return toResponse(load(id));
    }

    @Transactional
    public SellerProfileResponse replace(Long id, SellerProfileReplaceRequest req) {
        SellerProfile p = load(id);
        apply(p, req.shopName(), req.contactEmail(), req.description(), req.categories());
        return save(p);
    }

    /** Null or absent field = unchanged. Explicit null cannot clear a field. */
    @Transactional
    public SellerProfileResponse patch(Long id, SellerProfilePatchRequest req) {
        SellerProfile p = load(id);
        if (req.shopName() != null) p.setShopName(req.shopName().trim());
        if (req.contactEmail() != null) {
            String email = req.contactEmail().trim();
            checkEmailFree(email, p.getId());
            p.setContactEmail(email);
        }
        if (req.description() != null) p.setDescription(req.description().trim());
        if (req.categories() != null) p.setCategories(clean(req.categories()));
        return save(p);
    }

    @Transactional(readOnly = true)
    public List<SellerProfileResponse> searchByTag(String tag) {
        if (tag == null || tag.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "tag must not be blank");
        }
        return repository.findDistinctByTag(tag.trim()).stream().map(SellerProfileService::toResponse).toList();
    }

    private void apply(SellerProfile p, String shopName, String email, String description, Set<String> categories) {
        String e = email.trim();
        checkEmailFree(e, p.getId());
        p.setShopName(shopName.trim());
        p.setContactEmail(e);
        p.setDescription(description.trim());
        p.setCategories(clean(categories));
    }

    private void checkEmailFree(String email, Long selfId) {
        repository.findByEmailIgnoreCase(email).filter(o -> !o.getId().equals(selfId)).ifPresent(o -> {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "contact email already in use");
        });
    }

    private SellerProfileResponse save(SellerProfile p) {
        try {
            return toResponse(repository.saveAndFlush(p));
        } catch (DataIntegrityViolationException ex) { // concurrent duplicate slips past the pre-check
            throw new ResponseStatusException(HttpStatus.CONFLICT, "contact email already in use");
        }
    }

    private SellerProfile load(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "profile " + id + " not found"));
    }

    private static Set<String> clean(Set<String> in) {
        Set<String> out = new LinkedHashSet<>();
        in.forEach(s -> out.add(s.trim()));
        return out;
    }

    static SellerProfileResponse toResponse(SellerProfile p) {
        return new SellerProfileResponse(p.getId(), p.getShopName(), p.getContactEmail(), p.getDescription(),
                new LinkedHashSet<>(p.getCategories()));
    }
}
