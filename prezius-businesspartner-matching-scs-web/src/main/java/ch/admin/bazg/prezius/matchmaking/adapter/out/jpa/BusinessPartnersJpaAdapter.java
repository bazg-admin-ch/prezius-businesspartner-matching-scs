package ch.admin.bazg.prezius.matchmaking.adapter.out.jpa;

import ch.admin.bazg.prezius.matchmaking.application.ports.input.BusinessPartnerSearchCriteria;
import ch.admin.bazg.prezius.matchmaking.application.ports.out.persistence.SearchBusinessPartnerPort;
import ch.admin.bazg.prezius.matchmaking.application.ports.out.persistence.StoreBusinessPartnersPort;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner_;
import ch.admin.bit.jeap.db.tx.TransactionalReadReplica;
import jakarta.persistence.metamodel.SingularAttribute;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
@Transactional
class BusinessPartnersJpaAdapter implements StoreBusinessPartnersPort, SearchBusinessPartnerPort {

    private final BusinessPartnerRepository businessPartnerRepository;

    @Override
    public BusinessPartner store(final BusinessPartner businessPartner) {
        return businessPartnerRepository.save(businessPartner);
    }

    @Override
    public void storeAll(final List<BusinessPartner> businessPartners) {
        businessPartnerRepository.saveAll(businessPartners);
    }

    @Override
    @TransactionalReadReplica
    public Page<BusinessPartner> search(final BusinessPartnerSearchCriteria searchCriteria) {
        final var specification = businessPartnerSpecification(searchCriteria);
        final Pageable pageable = PageRequest.of(searchCriteria.pageIndex(), searchCriteria.pageSize(), Sort.by("id").ascending());
        return businessPartnerRepository.findAll(specification, pageable);
    }

    private Specification<BusinessPartner> businessPartnerSpecification(final BusinessPartnerSearchCriteria input) {
        Specification<BusinessPartner> specification = (root, query, cb) -> null;

        specification = addStringLikeIgnoreCaseCondition(specification, input.nameFilter(), BusinessPartner_.name);
        specification = addStringLikeIgnoreCaseCondition(specification, input.streetFilter(), BusinessPartner_.addressStreet);
        specification = addStringLikeIgnoreCaseCondition(specification, input.cityFilter(), BusinessPartner_.addressCity);
        specification = addStringLikeIgnoreCaseCondition(specification, input.countryFilter(), BusinessPartner_.addressCountry);
        specification = addCondition(specification, input.idFilter(), searchTerm -> BusinessPartnerSpecification.equals(searchTerm, BusinessPartner_.id));

        return specification;
    }

    private Specification<BusinessPartner> addStringLikeIgnoreCaseCondition(final Specification<BusinessPartner> currentSpec, final String value,
                                                                            final SingularAttribute<BusinessPartner, String> entityAttribute) {
        return addCondition(currentSpec, value, searchTerm -> BusinessPartnerSpecification.stringLikeIgnoreCase(searchTerm, entityAttribute));
    }

    private <T> Specification<BusinessPartner> addCondition(final Specification<BusinessPartner> currentSpec, final T value,
                                                            final Function<T, Specification<BusinessPartner>> specFunction) {
        if (value != null) {
            return currentSpec.and(specFunction.apply(value));
        }
        return currentSpec;
    }
}
