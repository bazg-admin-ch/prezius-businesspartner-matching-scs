import {ComponentFixture, TestBed} from '@angular/core/testing';

import {BusinessPartnersMatchingComponent} from './business-partners-matching.component';
import {Store} from '@ngrx/store';
import {provideHttpClientTesting} from '@angular/common/http/testing';
import {TranslateModule} from '@ngx-translate/core';
import {provideMockStore} from '@ngrx/store/testing';
import {NO_ERRORS_SCHEMA} from '@angular/core';
import {StoreModule} from '@ngrx/store';

describe('BusinessPartnersMatchingComponent', () => {
  let component: BusinessPartnersMatchingComponent;
  let fixture: ComponentFixture<BusinessPartnersMatchingComponent>;
  let fakeStore: Store;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [BusinessPartnersMatchingComponent, TranslateModule.forRoot(), StoreModule.forRoot({})],
      providers: [provideMockStore({}), provideHttpClientTesting()],
      schemas: [NO_ERRORS_SCHEMA],
    });
    fakeStore = TestBed.inject(Store);
  });

  beforeEach((): void => {
    fixture = TestBed.createComponent(BusinessPartnersMatchingComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

});
