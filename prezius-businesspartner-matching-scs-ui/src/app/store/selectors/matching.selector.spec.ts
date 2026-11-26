import {BusinessPartner, LegacyOwner, MatchingSelection} from '../../model/matching.model';
import {matchingSelector, selectedLegacyOwnersSelector} from './matching.selector';

describe('Matching selector', () => {
  it('should select the matching selection', () => {
    const mockState: MatchingSelection = {
      selectedLegacyOwners: [{
        name: 'owner-name'
      } as LegacyOwner],
      selectedBusinessPartner: {} as BusinessPartner
    } as MatchingSelection;

    expect(matchingSelector.projector(mockState)).toStrictEqual({'selectedBusinessPartner': {}, 'selectedLegacyOwners': [{'name': 'owner-name'}]});
  });

  it('selectedLegacyOwnersSelector should return empty array if no legacy owner selected', () => {
    const mockState: MatchingSelection = {
      selectedLegacyOwners: null,
      selectedBusinessPartner: {} as BusinessPartner
    } as any as MatchingSelection;

    expect(selectedLegacyOwnersSelector.projector(mockState)).toStrictEqual([]);
  });

  it('selectedLegacyOwnersSelector should return empty array if no state set', () => {
    const mockState: MatchingSelection = null as any as MatchingSelection;

    expect(selectedLegacyOwnersSelector.projector(mockState)).toStrictEqual([]);
  });
});
