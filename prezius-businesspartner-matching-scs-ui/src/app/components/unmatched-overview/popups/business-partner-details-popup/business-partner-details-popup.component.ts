import {Component, inject, OnInit} from '@angular/core';
import {DialogRef} from '@angular/cdk/dialog';
import { QdContactData, QdSectionConfig, QdDialogModule, QdSectionModule, QdContactCardModule, QdButtonModule } from '@quadrel-enterprise-ui/framework';
import { TranslatePipe } from '@ngx-translate/core';

@Component({
    selector: 'app-business-partner-details-popup',
    templateUrl: './business-partner-details-popup.component.html',
    imports: [
        QdDialogModule,
        QdSectionModule,
        QdContactCardModule,
        QdButtonModule,
        TranslatePipe,
    ],
})
export class BusinessPartnerDetailsPopupComponent implements OnInit {
  private readonly dialogRef: DialogRef<string> = inject(DialogRef<string>);

  selectedBusinessPartner?: QdContactData;
  selectedBusinessPartnerSectionConfig: QdSectionConfig;

  constructor() {
    this.selectedBusinessPartnerSectionConfig = {
      title: {
        i18n: 'i18n.matchmaking.steps.business-partner.details.popup.section.name'
      }
    }
  }

  ngOnInit(): void {
    this.selectedBusinessPartner = {
      address: {
        city: this.dialogRef.config.data.city,
        street: this.dialogRef.config.data.addressStreet,
        countryCode: this.dialogRef.config.data.country,
        postalCode: this.dialogRef.config.data.zipCode
      },
      businessPartnerId: this.dialogRef.config.data.id,
      companyName: this.dialogRef.config.data.name,
      emailAddress: this.dialogRef.config.data.email,
      phoneNumber: this.dialogRef.config.data.phoneNumber,
      contactFunction: {i18n: 'i18n.matchmaking.steps.business-partner.details.popup.contact.header'},
    }
  }

  close(): void {
    this.dialogRef.close();
  }
}
