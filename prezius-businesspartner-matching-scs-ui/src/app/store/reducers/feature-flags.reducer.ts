import { createReducer, on } from '@ngrx/store';
import { featureFlagsReceived, loadFeatureFlagsFailed } from '../actions/feature-flag.action';
import { FeatureFlags } from '../../model/feature-flags.model';

export const initialFeatureFlagsState: FeatureFlags = {
  PREZIUS_3_0: false
} as FeatureFlags;

export const featureFlagsReducer = createReducer(
  initialFeatureFlagsState,
  on(featureFlagsReceived, (state, { featureFlags }) => ({
    ...state,
    ...featureFlags,
  })),
  on(loadFeatureFlagsFailed, (state, { error }) => ({ ...state, error })),
);
