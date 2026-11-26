package ch.admin.bazg.prezius.matchmaking.adapter.out.jpa;

import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.metamodel.SingularAttribute;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
class BusinessPartnerSpecification {

    public static Specification<BusinessPartner> stringLikeIgnoreCase(final String searchTerm, final SingularAttribute<BusinessPartner, String> entityAttribute) {
        return (root, query, criteriaBuilder) -> {
            final Expression<String> lowerName = criteriaBuilder.lower(criteriaBuilder.treat(root, BusinessPartner.class).get(entityAttribute));
            return criteriaBuilder.like(lowerName, likeStringIgnoreCase(searchTerm));
        };
    }

    public static Specification<BusinessPartner> equals(final String searchTerm, final SingularAttribute<BusinessPartner, String> entityAttribute) {
        return (root, query, criteriaBuilder) -> {
            final Expression<String> equalColumnReference = criteriaBuilder.treat(root, BusinessPartner.class).get(entityAttribute);
            return criteriaBuilder.equal(equalColumnReference, searchTerm);
        };
    }

    private static String likeStringIgnoreCase(final String string) {
        return "%" + string.toLowerCase() + "%";
    }
}
