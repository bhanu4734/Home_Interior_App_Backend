package com.interiorhub.interiorhub.specification;

import com.interiorhub.interiorhub.entity.DesignTemplate;
import org.springframework.data.jpa.domain.Specification;

public class DesignTemplateSpecification {

    public static Specification<DesignTemplate> isActive() {
        return (root, query, cb) -> cb.isTrue(root.get("active"));
    }

    public static Specification<DesignTemplate> hasHomeType(String homeType) {
        return (root, query, cb) -> (homeType == null || homeType.isEmpty()) ? null : cb.equal(root.get("homeType"), homeType);
    }

    public static Specification<DesignTemplate> hasBudgetLevel(String budgetLevel) {
        return (root, query, cb) -> (budgetLevel == null || budgetLevel.isEmpty()) ? null : cb.equal(root.get("budgetLevel"), budgetLevel);
    }

    public static Specification<DesignTemplate> hasStyle(String style) {
        return (root, query, cb) -> (style == null || style.isEmpty()) ? null : cb.equal(root.get("style"), style);
    }

    public static Specification<DesignTemplate> hasPriority(String priority) {
        return (root, query, cb) -> (priority == null || priority.isEmpty()) ? null : cb.equal(root.get("priority"), priority);
    }
}
