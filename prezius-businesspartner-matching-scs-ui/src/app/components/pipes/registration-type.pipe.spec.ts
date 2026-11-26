import {RegistrationDto} from '../../modules/openapi';
import {ToRegistrationTypePipe} from './registration-type.pipe';
import SubTypeEnum = RegistrationDto.SubTypeEnum;

describe('ToRegistrationTypePipe', (): void => {
  const pipe: ToRegistrationTypePipe = new ToRegistrationTypePipe();

  test.each([
    [SubTypeEnum.MeltersLicence, 'i18n.matchmaking.steps.business-owner.details.popup.registrations.meltersLicence'],
    [SubTypeEnum.IndividualMeltersLicence, 'i18n.matchmaking.steps.business-owner.details.popup.registrations.individualMeltersLicence'],
    [SubTypeEnum.AssayerLicence, 'i18n.matchmaking.steps.business-owner.details.popup.registrations.assayersLicence'],
    [SubTypeEnum.PurchaseLicence, 'i18n.matchmaking.steps.business-owner.details.popup.registrations.purchaseLicence'],
    [SubTypeEnum.PurchaseRegistration, 'i18n.matchmaking.steps.business-owner.details.popup.registrations.purchaseRegistration'],
    [SubTypeEnum.AdditionalLicenceForTradingInBanking, 'i18n.matchmaking.steps.business-owner.details.popup.registrations.additionalLicenceForTradingInBanking'],
    [SubTypeEnum.ResponsibilityMark, 'i18n.matchmaking.steps.business-owner.details.popup.registrations.responsibilityMark'],
    [SubTypeEnum.MeltersMark, 'i18n.matchmaking.steps.business-owner.details.popup.registrations.meltersMark'],
    [SubTypeEnum.IndividualMeltersMark, 'i18n.matchmaking.steps.business-owner.details.popup.registrations.individualMeltersMark'],
    [SubTypeEnum.AssayersMark, 'i18n.matchmaking.steps.business-owner.details.popup.registrations.assayersMark'],
    [SubTypeEnum.CollectiveResponsibilityMark, 'i18n.matchmaking.steps.business-owner.details.popup.registrations.collectiveResponsibilityMark'],
    [undefined, 'n/a'],
  ])('%s should be mapped to %s', (input: SubTypeEnum | undefined, expected: string): void => {
    expect(pipe.transform(input)).toBe(expected);
  });
});
