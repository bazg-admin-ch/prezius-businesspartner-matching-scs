import {ComponentFixture, TestBed} from '@angular/core/testing';

import {LegacyOwnerDetailsPopupComponent} from './legacy-owner-details-popup.component';
import {DialogRef} from '@angular/cdk/dialog';
import {CUSTOM_ELEMENTS_SCHEMA} from '@angular/core';
import {TranslateNoOpLoader, TranslateLoader, TranslateModule, TranslateService} from '@ngx-translate/core';
import {ToRegistrationTypePipe} from '../../../pipes/registration-type.pipe';
import {EMPTY} from 'rxjs';
import {StoreModule} from '@ngrx/store';

describe('LegacyOwnerDetailsPopupComponent', () => {
  let component: LegacyOwnerDetailsPopupComponent;
  let fixture: ComponentFixture<LegacyOwnerDetailsPopupComponent>;
  const dialogSpy = {
    close: jest.fn(),
    keydownEvents: EMPTY,
    config: {
      data: {
        street: 'myStreet',
        city: 'myCity',
        country: 'myCountry',
        zipCode: 'myZipCode',
        name: 'myName',
        email: 'myEmail',
        phoneNumberInternational: 'myPhoneNumberInternational',
        registrations: []
      }
    }
  };

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [
        LegacyOwnerDetailsPopupComponent,
        StoreModule.forRoot({}),
        TranslateModule.forRoot({
          loader: {provide: TranslateLoader, useClass: TranslateNoOpLoader}
        })
      ],
      providers: [
        {
          provide: DialogRef,
          useValue: dialogSpy
        },
        TranslateService,
        ToRegistrationTypePipe
      ],
      schemas: [CUSTOM_ELEMENTS_SCHEMA],
    })
      .compileComponents();

    fixture = TestBed.createComponent(LegacyOwnerDetailsPopupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should set the legacy owner data', () => {
    expect(component.selectedLegacyOwnerData!.address!.city).toEqual('myCity');
    expect(component.selectedLegacyOwnerData!.address!.street).toEqual('myStreet');
    expect(component.selectedLegacyOwnerData!.address!.countryCode).toEqual('myCountry');
    expect(component.selectedLegacyOwnerData!.address!.postalCode).toEqual('myZipCode');
    expect(component.selectedLegacyOwnerData!.companyName).toEqual('myName');
    expect(component.selectedLegacyOwnerData!.emailAddress).toEqual('myEmail');
    expect(component.selectedLegacyOwnerData!.phoneNumber).toEqual('myPhoneNumberInternational');
  });
});
