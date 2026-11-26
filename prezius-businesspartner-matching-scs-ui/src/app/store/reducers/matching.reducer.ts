import {createReducer, on} from '@ngrx/store';
import {BusinessPartner, MatchingSelection} from '../../model/matching.model';
import {resetState, updateSelectedBusinessPartner, updateSelectedLegacyOwners} from '../actions/matching.action';

export const initialMatchingSelection: MatchingSelection = {
  selectedLegacyOwners: [],
  selectedBusinessPartner: {} as BusinessPartner
} as MatchingSelection;

export const matchingReducer = createReducer(
  initialMatchingSelection,
  on(updateSelectedLegacyOwners, (currentState: MatchingSelection, {selectedLegacyOwners}) => ({
    selectedBusinessPartner: currentState.selectedBusinessPartner,
    selectedLegacyOwners: selectedLegacyOwners,
  } as MatchingSelection)),
  on(updateSelectedBusinessPartner, (currentState: MatchingSelection, {selectedBusinessPartner}) => ({
    selectedBusinessPartner: selectedBusinessPartner,
    selectedLegacyOwners: currentState.selectedLegacyOwners,
  } as MatchingSelection)),
  on(resetState, (_: MatchingSelection) => (initialMatchingSelection)),
);
