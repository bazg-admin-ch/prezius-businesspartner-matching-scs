package ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.legacyowners;

import ch.admin.bazg.prezius.matchmaking.adapter.in.rest.ui.search.qdfilterv2.StringToQdFilterV2Converter;
import ch.admin.bazg.prezius.matchmaking.application.ports.in.usecase.GetUnmatchedLegacyOwnersUseCase;
import ch.admin.bazg.prezius.matchmaking.application.ports.input.UnmatchedLegacyOwnerSearchCriteria;
import tools.jackson.databind.ObjectMapper;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.stream.Stream;

@ExtendWith(MockitoExtension.class)
class GetUnmatchedLegacyOwnersControllerTest {

    @Spy
    StringToQdFilterV2Converter stringToQdFilterV2Converter = new StringToQdFilterV2Converter(new ObjectMapper());
    @Mock
    GetUnmatchedLegacyOwnersUseCase getUnmatchedLegacyOwnersUseCase;
    @Mock
    UnmatchedLegacyOwnersResponseDtoMapper unmatchedLegacyOwnersResponseDtoMapper;
    @InjectMocks
    GetUnmatchedLegacyOwnersController getUnmatchedLegacyOwnersController;

    @Captor
    ArgumentCaptor<UnmatchedLegacyOwnerSearchCriteria> searchCriteriaCaptor;

    @ParameterizedTest
    @MethodSource("provideTestData")
    void whenCalledWithFilter_thenFilterIsTranslatedCorrectly(final String filter, final UnmatchedLegacyOwnerSearchCriteria expectedSearchCriteria) {
        getUnmatchedLegacyOwnersController.uiApiLegacyOwnersUnmatchedGet(0, 0, filter);

        Mockito.verify(getUnmatchedLegacyOwnersUseCase).search(searchCriteriaCaptor.capture());
        Assertions.assertWith(searchCriteriaCaptor.getValue(), retrievedSearchCriteria -> {
            Assertions.assertThat(retrievedSearchCriteria).isNotNull();
            Assertions.assertThat(retrievedSearchCriteria).isEqualTo(expectedSearchCriteria);
        });
    }

    @Test
    void whenUnknownCategory_thenThrowException() {
        final String filter = """
                {"categories": [{"category":"some_unknown_category","items":["abc"]}]}""";
        Assertions.assertThatThrownBy(() -> getUnmatchedLegacyOwnersController.uiApiLegacyOwnersUnmatchedGet(0, 0, filter))
                  .isInstanceOf(IllegalArgumentException.class);
    }


    static Stream<Arguments> provideTestData() {
        return Stream.of(
                Arguments.of(
                        """
                                {"categories": [{"category":"name","items":["abc"]}]}""",
                        UnmatchedLegacyOwnerSearchCriteria.builder().nameFilter("abc").build()),
                Arguments.of(
                        """
                                {"categories": [{"category":"addressStreet","items":["def"]}]}""",
                        UnmatchedLegacyOwnerSearchCriteria.builder().addressStreetFilter("def").build()),
                Arguments.of(
                        """
                                {"categories": [{"category":"city","items":["ghi"]}]}""",
                        UnmatchedLegacyOwnerSearchCriteria.builder().cityFilter("ghi").build()),
                Arguments.of(
                        """
                                {"categories": [{"category":"country","items":["jkl"]}]}""",
                        UnmatchedLegacyOwnerSearchCriteria.builder().countryFilter("jkl").build()),
                Arguments.of(
                        """
                                {"categories": [{"category":"number","items":["mno"]}]}""",
                        UnmatchedLegacyOwnerSearchCriteria.builder().numberFilter("mno").build()),
                Arguments.of(
                        """
                                {"categories": [{"category":"number","items":[]}]}""",
                        UnmatchedLegacyOwnerSearchCriteria.builder().build()),
                Arguments.of(
                        """
                                {"categories": [{"category":"number","items":null}]}""",
                        UnmatchedLegacyOwnerSearchCriteria.builder().build()),
                Arguments.of(
                        """
                                {"categories": null}""",
                        UnmatchedLegacyOwnerSearchCriteria.builder().build()),
                Arguments.of(
                        null,
                        UnmatchedLegacyOwnerSearchCriteria.builder().build()));
    }
}