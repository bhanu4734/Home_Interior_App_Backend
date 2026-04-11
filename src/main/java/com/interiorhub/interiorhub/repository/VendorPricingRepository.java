package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.VendorPricing;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VendorPricingRepository extends JpaRepository<VendorPricing, Long> {
    Optional<VendorPricing> findByPincodeAndMaterialName(String pincode, String materialName);
}
