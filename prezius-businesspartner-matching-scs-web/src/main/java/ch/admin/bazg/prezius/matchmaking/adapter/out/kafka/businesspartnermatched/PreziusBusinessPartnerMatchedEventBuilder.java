package ch.admin.bazg.prezius.matchmaking.adapter.out.kafka.businesspartnermatched;


import ch.admin.bazg.prezius.event.bpmatching.BusinessPartnerReference;
import ch.admin.bazg.prezius.event.bpmatching.LegacyOwnerReference;
import ch.admin.bazg.prezius.event.bpmatching.PreziusBusinessPartnerMatchedEvent;
import ch.admin.bazg.prezius.event.bpmatching.PreziusBusinessPartnerMatchedEventReferences;
import ch.admin.bazg.prezius.matchmaking.adapter.out.kafka.KafkaProducerContractConfig;
import ch.admin.bit.jeap.domainevent.avro.AvroDomainEventBuilder;

import java.util.List;
import java.util.UUID;

class PreziusBusinessPartnerMatchedEventBuilder extends AvroDomainEventBuilder<PreziusBusinessPartnerMatchedEventBuilder, PreziusBusinessPartnerMatchedEvent> {

    private List<UUID> legacyOwnerIds;
    private String businessPartnerId;

    @Override
    protected String getServiceName() {
        return KafkaProducerContractConfig.SERVICE_NAME;
    }

    @Override
    protected String getSystemName() {
        return KafkaProducerContractConfig.SYSTEM_NAME;
    }

    @Override
    protected PreziusBusinessPartnerMatchedEventBuilder self() {
        return this;
    }

    protected PreziusBusinessPartnerMatchedEventBuilder() {
        super(PreziusBusinessPartnerMatchedEvent::new);
    }

    public static PreziusBusinessPartnerMatchedEventBuilder create() {
        return new PreziusBusinessPartnerMatchedEventBuilder();
    }

    public PreziusBusinessPartnerMatchedEventBuilder businessPartnerId(final String businessPartnerId) {
        this.businessPartnerId = businessPartnerId;

        return this;
    }

    public PreziusBusinessPartnerMatchedEventBuilder legacyOwnerIds(final List<UUID> legacyOwnerIds) {
        this.legacyOwnerIds = legacyOwnerIds;

        return this;
    }

    @Override
    public PreziusBusinessPartnerMatchedEvent build() {
        final List<LegacyOwnerReference> legacyOwnerReferences = legacyOwnerIds.stream()
                                                                               .map(legacyOwnerId -> LegacyOwnerReference.newBuilder().setLegacyOwnerId(legacyOwnerId.toString()).build())
                                                                               .toList();
        final BusinessPartnerReference businessPartnerMatchedReference = BusinessPartnerReference.newBuilder()
                                                                                                 .setBusinessPartnerId(businessPartnerId)
                                                                                                 .build();
        final PreziusBusinessPartnerMatchedEventReferences references = PreziusBusinessPartnerMatchedEventReferences.newBuilder()
                                                                                                                    .setBusinessPartnerReference(
                                                                                                                            businessPartnerMatchedReference)
                                                                                                                    .setLegacyOwnerReferences(legacyOwnerReferences)
                                                                                                                    .build();

        setReferences(references);
        return super.build();
    }

}
