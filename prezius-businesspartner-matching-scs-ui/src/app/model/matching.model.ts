import {BusinessPartnerItemDto, LegacyOwnerDto} from '../modules/openapi';

export interface LegacyOwner extends LegacyOwnerDto {
  street: string,
  marksAndLicences: number,
}

export type BusinessPartner = BusinessPartnerItemDto

export interface MatchingSelection {
  selectedLegacyOwners: LegacyOwner[],
  selectedBusinessPartner: BusinessPartner,
}

export interface SelectionInfo extends MatchingSelection {
  numberOfMarksAndLicences: number,
}
