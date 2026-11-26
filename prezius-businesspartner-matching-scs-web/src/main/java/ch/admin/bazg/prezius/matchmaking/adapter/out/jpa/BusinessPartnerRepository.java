package ch.admin.bazg.prezius.matchmaking.adapter.out.jpa;

import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusinessPartnerRepository extends JpaRepository<BusinessPartner, String> {

    Page<BusinessPartner> findAll(Specification<BusinessPartner> spec, Pageable pageable);
}
