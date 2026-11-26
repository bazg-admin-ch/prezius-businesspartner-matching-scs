import {inject, Injectable} from '@angular/core';
import {Observable} from 'rxjs';
import {POSTBusinessPartnerMatchesUIAPIService, UiApiMatchesPostRequest} from '../modules/openapi';
import {LegacyOwner, SelectionInfo} from '../model/matching.model';

@Injectable({providedIn: 'root'})
export class SubmitMatchingService {

  private readonly client: POSTBusinessPartnerMatchesUIAPIService = inject(POSTBusinessPartnerMatchesUIAPIService);

  submitPost(selectionInfo: SelectionInfo): Observable<any> {
    const payload: UiApiMatchesPostRequest = {
      businessPartnerId: selectionInfo.selectedBusinessPartner.id,
      legacyOwnerIds: selectionInfo.selectedLegacyOwners.map((legacyOwner: LegacyOwner): string => legacyOwner.id)
    }
    return this.client.uiApiMatchesPost(payload);
  }
}
