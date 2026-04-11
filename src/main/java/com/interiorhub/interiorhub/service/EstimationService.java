package com.interiorhub.interiorhub.service;

import com.interiorhub.interiorhub.dto.BOQItemDTO;
import com.interiorhub.interiorhub.dto.BOQResponseDTO;
import com.interiorhub.interiorhub.entity.VendorPricing;
import com.interiorhub.interiorhub.repository.VendorPricingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EstimationService {

    private final VendorPricingRepository vendorPricingRepository;

    // Fallback national average prices
    private final double FALLBACK_COMMERCIAL_PLY = 65.0;
    private final double FALLBACK_MARINE_PLY = 95.0;
    private final double FALLBACK_STD_LAMINATE = 40.0;
    private final double FALLBACK_PREM_LAMINATE = 80.0;
    private final double FALLBACK_STD_HINGES = 150.0;
    private final double FALLBACK_SOFT_HINGES = 350.0;

    public BOQResponseDTO estimateWardrobeCost(Double lengthFt, Double heightFt, String qualityTier, String pincode) {
        double areaSqft = lengthFt * heightFt;

        String plyType, finishType, hingeType;
        double laborRate;

        if ("Economy".equalsIgnoreCase(qualityTier)) {
            plyType = "Commercial Ply 18mm";
            finishType = "Standard Laminate";
            hingeType = "Hinges (Standard)";
            laborRate = 0.15; // 15% of material
        } else { // Premium
            plyType = "Marine Ply 18mm";
            finishType = "Premium Laminate";
            hingeType = "Hinges (Soft-close)";
            laborRate = 0.20; // 20% of material
        }

        // Carcass + Shutters roughly require 2.5x the frontal area in plywood.
        // Finish is applied to exposed areas (~1.5x frontal area).
        double plyQtySqft = areaSqft * 2.5;
        double finishQtySqft = areaSqft * 1.5;

        // Wastage factor
        double wastage = 1.15;
        plyQtySqft *= wastage;
        finishQtySqft *= wastage;

        // Hardware (Roughly 4 hinges per 2ft width of wardrobe)
        int doors = (int) Math.ceil(lengthFt / 2.0);
        int hingesQty = doors * 4;

        // Get prices (fallback if not found)
        double plyPrice = getPriceForMaterial(pincode, plyType, "Economy".equalsIgnoreCase(qualityTier) ? FALLBACK_COMMERCIAL_PLY : FALLBACK_MARINE_PLY);
        double finishPrice = getPriceForMaterial(pincode, finishType, "Economy".equalsIgnoreCase(qualityTier) ? FALLBACK_STD_LAMINATE : FALLBACK_PREM_LAMINATE);
        double hingePrice = getPriceForMaterial(pincode, hingeType, "Economy".equalsIgnoreCase(qualityTier) ? FALLBACK_STD_HINGES : FALLBACK_SOFT_HINGES);

        // Calculate Costs
        double plyCost = plyQtySqft * plyPrice;
        double finishCost = finishQtySqft * finishPrice;
        double hardwareCost = hingesQty * hingePrice;

        double totalMaterialCost = plyCost + finishCost + hardwareCost;
        double laborCost = totalMaterialCost * laborRate;
        double totalCost = totalMaterialCost + laborCost;

        List<BOQItemDTO> breakdown = new ArrayList<>();
        breakdown.add(new BOQItemDTO(plyType, String.format("%.2f sqft", plyQtySqft), Math.round(plyCost * 100.0) / 100.0));
        breakdown.add(new BOQItemDTO(finishType, String.format("%.2f sqft", finishQtySqft), Math.round(finishCost * 100.0) / 100.0));
        breakdown.add(new BOQItemDTO(hingeType, hingesQty + " pieces", Math.round(hardwareCost * 100.0) / 100.0));
        breakdown.add(new BOQItemDTO("Labor & Installation", "Lump sum", Math.round(laborCost * 100.0) / 100.0));

        return new BOQResponseDTO(Math.round(totalCost * 100.0) / 100.0, breakdown);
    }

    private double getPriceForMaterial(String pincode, String materialName, double fallbackPrice) {
        return vendorPricingRepository.findByPincodeAndMaterialName(pincode, materialName)
                .map(VendorPricing::getPricePerUnit)
                .orElse(fallbackPrice);
    }
}
