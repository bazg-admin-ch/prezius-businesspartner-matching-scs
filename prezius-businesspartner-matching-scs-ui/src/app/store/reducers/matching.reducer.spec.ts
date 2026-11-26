import {matchingReducer, initialMatchingSelection} from './matching.reducer';
import {resetState, updateSelectedBusinessPartner, updateSelectedLegacyOwners} from '../actions/matching.action';
import {BusinessPartner, LegacyOwner, MatchingSelection} from '../../model/matching.model';
import {Action} from '@ngrx/store';

describe('Matching Reducer Test', (): void => {
  it('should set the initial state of the matching selection', () => {
    const action = {} as Action;
    const state: MatchingSelection = matchingReducer(initialMatchingSelection, action);

    expect(state).toBe(initialMatchingSelection);
  });

  it('should update the state of the selected legacy owners', () => {
    const legacyOwner = {} as LegacyOwner;
    const action = updateSelectedLegacyOwners({
      selectedLegacyOwners: [legacyOwner]
    });
    const state: MatchingSelection = matchingReducer(initialMatchingSelection, action);
    expect(state.selectedLegacyOwners).toStrictEqual([legacyOwner]);
  });

  it('should update the state of the selected business partner', () => {
    const businessPartner = {} as BusinessPartner;
    const action = updateSelectedBusinessPartner({
      selectedBusinessPartner: businessPartner
    });
    const state: MatchingSelection = matchingReducer(initialMatchingSelection, action);
    expect(state.selectedBusinessPartner).toStrictEqual(businessPartner);
  });

  it('should reset the state', () => {
    const businessPartner = {} as BusinessPartner;
    const action = resetState();
    const state: MatchingSelection = matchingReducer(initialMatchingSelection, action);
    expect(state).toStrictEqual(initialMatchingSelection);
  });
});
