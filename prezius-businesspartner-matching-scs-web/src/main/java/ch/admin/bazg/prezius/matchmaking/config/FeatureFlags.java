package ch.admin.bazg.prezius.matchmaking.config;


import org.togglz.core.Feature;
import org.togglz.core.annotation.Label;

public enum FeatureFlags implements Feature {

    @Label("Test feature flag")
    PREZIUS_TEST_FEATURE_FLAG,

    @Label("This flag enables PREZIUS_3_0")
    PREZIUS_3_0

}
