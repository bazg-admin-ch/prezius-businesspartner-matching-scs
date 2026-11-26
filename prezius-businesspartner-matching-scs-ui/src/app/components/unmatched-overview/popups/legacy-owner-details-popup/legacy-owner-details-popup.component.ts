import {Component, inject, OnInit} from '@angular/core';
import {DialogRef} from '@angular/cdk/dialog';
import {LegacyOwner} from '../../../../model/matching.model';
import { QdContactData, QdSectionConfig, QdTableConfig, QdTableData, QdDialogModule, QdSectionModule, QdContactCardModule, QdTableModule, QdButtonModule } from '@quadrel-enterprise-ui/framework';
import { TranslateService, TranslatePipe } from '@ngx-translate/core';
import {ToRegistrationTypePipe} from '../../../pipes/registration-type.pipe';

export type columns = 'subType' | 'shabSequenceNumber' | 'registeredOn' | 'status';

@Component({
    selector: 'app-legacy-owner-details-popup',
    templateUrl: './legacy-owner-details-popup.component.html',
    imports: [
        QdDialogModule,
        QdSectionModule,
        QdContactCardModule,
        QdTableModule,
        QdButtonModule,
        TranslatePipe,
    ],
})
export class LegacyOwnerDetailsPopupComponent implements OnInit {

  selectedLegacyOwnersSectionConfig: QdSectionConfig;
  selectedLegacyOwnerData?: QdContactData;
  marksAndLicencesSectionConfig: QdSectionConfig;
  marksAndLicencesTableConfig: QdTableConfig<columns>;
  data?: QdTableData<'subType' | 'shabSequenceNumber' | 'registeredOn' | 'status'>;

  private readonly dialogRef: DialogRef<string> = inject(DialogRef<string>);
  private readonly translate: TranslateService = inject(TranslateService);
  private readonly registerTypePipe: ToRegistrationTypePipe = inject(ToRegistrationTypePipe);

  constructor() {
    this.selectedLegacyOwnersSectionConfig = {
      title: {
        i18n: 'i18n.matchmaking.steps.business-owner.details.popup.section.name'
      }
    }
    this.marksAndLicencesSectionConfig = {
      title: {
        i18n: 'i18n.matchmaking.steps.business-owner.details.popup.marksAndLicences.name'
      }
    }
    this.marksAndLicencesTableConfig = {
      columns: [
        {
          column: 'subType',
          type: 'text',
        },
        {
          column: 'shabSequenceNumber',
          type: 'text',
        },
        {
          column: 'registeredOn',
          type: 'date',
        },
        {
          column: 'status',
          type: 'chip',
          options: {
            isTranslated: true,
            state: {
              ACTIVE: 'positive',
              INACTIVE: 'inactive',
            },
          },
        },
      ],
      whichColumnFillsWidth: 'harmonized',
      i18ns: 'i18n.matchmaking.steps.business-owner.details.popup.table.headers',
    }
  }

  ngOnInit(): void {
    const selectedLegacyOwner: LegacyOwner = this.dialogRef.config.data;
    this.selectedLegacyOwnerData = {
      contactFunction: {i18n: 'i18n.matchmaking.steps.business-owner.details.popup.section.contactFunction'},
      address: {
        street: selectedLegacyOwner.street,
        city: selectedLegacyOwner.city,
        countryCode: selectedLegacyOwner.country,
        postalCode: selectedLegacyOwner.zipCode,
      },
      companyName: selectedLegacyOwner.name,
      emailAddress: selectedLegacyOwner.email,
      phoneNumber: selectedLegacyOwner.phoneNumberInternational,
    };
    this.data = selectedLegacyOwner.registrations.map(value => {
      return {
        ...value,
        subType: this.translate.instant(this.registerTypePipe.transform(value.subType)),
      }
    });
  }

  close(): void {
    this.dialogRef.close();
  }

}
