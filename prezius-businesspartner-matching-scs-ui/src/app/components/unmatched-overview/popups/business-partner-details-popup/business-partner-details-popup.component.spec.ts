import {ComponentFixture, TestBed} from '@angular/core/testing';

import {BusinessPartnerDetailsPopupComponent} from './business-partner-details-popup.component';
import {DialogRef} from '@angular/cdk/dialog';
import {CUSTOM_ELEMENTS_SCHEMA} from '@angular/core';
import {TranslateNoOpLoader, TranslateLoader, TranslateModule, TranslateService} from '@ngx-translate/core';
import {EMPTY} from 'rxjs';
import {StoreModule} from '@ngrx/store';

describe('BusinessPartnerDetailsPopupComponent', () => {
  let component: BusinessPartnerDetailsPopupComponent;
  let fixture: ComponentFixture<BusinessPartnerDetailsPopupComponent>;
  const dialogSpy = {
    close: jest.fn(),
    keydownEvents: EMPTY,
    config: {
      data: {
        city: 'myCity',
        addressStreet: 'myStreet',
        country: 'myCountryCode',
        zipCode: 'myPostalCode',
        id: 'myBusinessPartnerId',
        name: 'myCompanyName',
        email: 'myEmailAddress',
        phoneNumber: 'myPhoneNumber',
      }
    },
  };

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [
        BusinessPartnerDetailsPopupComponent,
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
      ],
      schemas: [CUSTOM_ELEMENTS_SCHEMA],
    })
      .compileComponents();

    fixture = TestBed.createComponent(BusinessPartnerDetailsPopupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should set the business partner data', () => {
    expect(component.selectedBusinessPartner!.address!.city).toEqual('myCity');
    expect(component.selectedBusinessPartner!.address!.street).toEqual('myStreet');
    expect(component.selectedBusinessPartner!.address!.countryCode).toEqual('myCountryCode');
    expect(component.selectedBusinessPartner!.address!.postalCode).toEqual('myPostalCode');
    expect(component.selectedBusinessPartner!.businessPartnerId).toEqual('myBusinessPartnerId');
    expect(component.selectedBusinessPartner!.companyName).toEqual('myCompanyName');
    expect(component.selectedBusinessPartner!.emailAddress).toEqual('myEmailAddress');
    expect(component.selectedBusinessPartner!.phoneNumber).toEqual('myPhoneNumber');
  });

  it('should close the popup', () => {
    component.close();
    expect(dialogSpy.close).toHaveBeenCalled();
  });
});
