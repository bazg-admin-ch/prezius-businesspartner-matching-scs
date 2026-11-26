import {createSelector, DefaultProjectorFn, MemoizedSelector} from '@ngrx/store';
import {AppState} from '../reducers/app.reducer';
import {LegacyOwner, MatchingSelection} from '../../model/matching.model';

export const matchingSelection: (state: AppState) => MatchingSelection = (state: AppState): MatchingSelection => state.matchingSelection;

export const matchingSelector: MemoizedSelector<AppState, MatchingSelection, DefaultProjectorFn<MatchingSelection>> = createSelector(
  matchingSelection,
  (matching: MatchingSelection): MatchingSelection => matching,
);

export const selectedLegacyOwnersSelector: MemoizedSelector<AppState, LegacyOwner[], (s1: MatchingSelection) => LegacyOwner[]> = createSelector(
  matchingSelector,
  (matching: MatchingSelection): LegacyOwner[] => matching?.selectedLegacyOwners ?? []
);
