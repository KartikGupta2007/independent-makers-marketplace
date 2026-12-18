package edu.sst.independentmakersmarketplace.repository;

import edu.sst.independentmakersmarketplace.entity.SellerProfile;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SellerProfileRepository extends JpaRepository<SellerProfile, Long> {

    @Query("select s from SellerProfile s where lower(s.contactEmail) = lower(:email)")
    Optional<SellerProfile> findByEmailIgnoreCase(@Param("email") String email);

    @Query("select distinct s from SellerProfile s join s.categories c where lower(c) = lower(:tag) order by s.id")
    List<SellerProfile> findDistinctByTag(@Param("tag") String tag);
}
