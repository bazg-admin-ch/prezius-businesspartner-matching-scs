package ch.admin.bazg.prezius.matchmaking.common;


import ch.admin.bazg.prezius.matchmaking.adapter.out.jpa.BusinessPartnerRepository;
import ch.admin.bazg.prezius.matchmaking.common.mocks.ITMockConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import static ch.admin.bazg.prezius.matchmaking.common.mocks.MockProfiles.MOCK_DATAHUB;
import static ch.admin.bazg.prezius.matchmaking.common.mocks.MockProfiles.MOCK_MESSAGESENDER;
import static ch.admin.bazg.prezius.matchmaking.common.mocks.MockProfiles.MOCK_RESTCLIENT;
import static ch.admin.bazg.prezius.matchmaking.common.mocks.MockProfiles.TEST;


@ActiveProfiles({TEST, MOCK_MESSAGESENDER, MOCK_DATAHUB, MOCK_RESTCLIENT})
@SpringBootTest(classes = ITMockConfiguration.class,
                properties = {"kafka.enabled=false"})
@Sql(scripts = {"/cleanup.sql"}, executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
public abstract class ITBase {

    @Autowired
    protected BusinessPartnerRepository businessPartnerRepository;

}
