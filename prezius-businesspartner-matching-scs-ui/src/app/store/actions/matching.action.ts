import {createAction, props} from '@ngrx/store';
import {BusinessPartner, LegacyOwner, SelectionInfo} from '../../model/matching.model';

export const updateSelectedLegacyOwners = createAction('[LegacyOwners] Update selected legacy owners', props<{ selectedLegacyOwners: LegacyOwner[] }>());
export const updateSelectedBusinessPartner = createAction('[BusinessPartner] Update selected business partner', props<{ selectedBusinessPartner: BusinessPartner }>());
export const resetState = createAction('[BusinessPartner] Reset app state');
export const submitMatching = createAction('[BusinessPartner] Submit matching', props<{ payload: SelectionInfo, failCallback: any, successCallback: any }>());
