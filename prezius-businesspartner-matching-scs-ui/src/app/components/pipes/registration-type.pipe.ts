import {Pipe, PipeTransform} from '@angular/core';
import {RegistrationDto} from '../../modules/openapi';
import SubTypeEnum = RegistrationDto.SubTypeEnum;

@Pipe({
  name: 'translateRegistrationType',
  standalone: true
})
export class ToRegistrationTypePipe implements PipeTransform {
  transform(registrationDetailType: SubTypeEnum | undefined): string {
    switch (registrationDetailType) {
      case SubTypeEnum.MeltersLicence:
        return 'i18n.matchmaking.steps.business-owner.details.popup.registrations.meltersLicence';
      case SubTypeEnum.IndividualMeltersLicence:
        return 'i18n.matchmaking.steps.business-owner.details.popup.registrations.individualMeltersLicence';
      case SubTypeEnum.AssayerLicence:
        return 'i18n.matchmaking.steps.business-owner.details.popup.registrations.assayersLicence';
      case SubTypeEnum.PurchaseLicence:
        return 'i18n.matchmaking.steps.business-owner.details.popup.registrations.purchaseLicence';
      case SubTypeEnum.PurchaseRegistration:
        return 'i18n.matchmaking.steps.business-owner.details.popup.registrations.purchaseRegistration';
      case SubTypeEnum.AdditionalLicenceForTradingInBanking:
        return 'i18n.matchmaking.steps.business-owner.details.popup.registrations.additionalLicenceForTradingInBanking';
      case SubTypeEnum.ResponsibilityMark:
        return 'i18n.matchmaking.steps.business-owner.details.popup.registrations.responsibilityMark';
      case SubTypeEnum.MeltersMark:
        return 'i18n.matchmaking.steps.business-owner.details.popup.registrations.meltersMark';
      case SubTypeEnum.IndividualMeltersMark:
        return 'i18n.matchmaking.steps.business-owner.details.popup.registrations.individualMeltersMark';
      case SubTypeEnum.AssayersMark:
        return 'i18n.matchmaking.steps.business-owner.details.popup.registrations.assayersMark';
      case SubTypeEnum.CollectiveResponsibilityMark:
        return 'i18n.matchmaking.steps.business-owner.details.popup.registrations.collectiveResponsibilityMark';
      default:
        return 'n/a';
    }
  }
}
