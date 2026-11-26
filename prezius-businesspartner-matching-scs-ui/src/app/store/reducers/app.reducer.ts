import {FeatureFlags} from '../../model/feature-flags.model';
import {MatchingSelection} from '../../model/matching.model';

export interface AppState {
  featureFlags: FeatureFlags;
  matchingSelection: MatchingSelection;
}
