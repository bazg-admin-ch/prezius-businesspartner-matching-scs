package ch.admin.bazg.prezius.matchmaking.application.ports.out.persistence;


import ch.admin.bazg.prezius.matchmaking.domain.persisted.BusinessPartner;

import java.util.List;

public interface StoreBusinessPartnersPort {

    BusinessPartner store(BusinessPartner businessPartner);

    void storeAll(List<BusinessPartner> businessPartners);

}
