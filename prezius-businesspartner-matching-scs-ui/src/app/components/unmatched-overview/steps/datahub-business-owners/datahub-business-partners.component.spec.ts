import {ComponentFixture, TestBed} from '@angular/core/testing';

import {DatahubBusinessPartnersComponent} from './datahub-business-partners.component';
import {MockStore, provideMockStore} from '@ngrx/store/testing';
import {provideHttpClient} from '@angular/common/http';
import {provideHttpClientTesting} from '@angular/common/http/testing';
import {provideRouter} from '@angular/router';
import {QdMockFrameworkModule, QdSpinnerModule} from '@quadrel-enterprise-ui/framework';
import {CUSTOM_ELEMENTS_SCHEMA} from '@angular/core';
import {TranslateModule} from '@ngx-translate/core';
import {StoreModule} from '@ngrx/store';

describe('DatahubBusinessPartnersComponent', () => {
  let component: DatahubBusinessPartnersComponent;
  let fixture: ComponentFixture<DatahubBusinessPartnersComponent>;
  let store: MockStore;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [
        DatahubBusinessPartnersComponent,
        QdMockFrameworkModule,
        QdSpinnerModule,
        TranslateModule.forRoot(),
        StoreModule.forRoot({}),
      ],
      providers: [
        provideHttpClient(),
        provideHttpClientTesting(),
        provideRouter([]),
        provideMockStore(),
      ],
      schemas: [CUSTOM_ELEMENTS_SCHEMA],
    })
      .compileComponents();

    fixture = TestBed.createComponent(DatahubBusinessPartnersComponent);
    store = TestBed.inject(MockStore)
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should update the store when a new legacy business owner is selected', () => {
    const dispatchSpy = jest.spyOn(store, 'dispatch')

    component.updateSelectedBusinessPartner([]);

    expect(dispatchSpy).toHaveBeenCalled();
  });
});
