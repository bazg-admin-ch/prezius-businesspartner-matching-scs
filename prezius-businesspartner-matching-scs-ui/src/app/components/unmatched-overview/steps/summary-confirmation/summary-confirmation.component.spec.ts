import {ComponentFixture, TestBed} from '@angular/core/testing';

import {SummaryConfirmationComponent} from './summary-confirmation.component';
import {MockStore, provideMockStore} from '@ngrx/store/testing';
import {AppState} from '../../../../store/reducers/app.reducer';
import {QdDialogService, QdDialogSize} from '@quadrel-enterprise-ui/framework';
import {BusinessPartner, SelectionInfo} from '../../../../model/matching.model';
import {SubmitPopupComponent} from '../../popups/submit-popup/submit-popup.component';
import {CUSTOM_ELEMENTS_SCHEMA} from '@angular/core';
import {FeatureFlags} from '../../../../model/feature-flags.model';
import {of} from 'rxjs';
import {TranslateModule} from '@ngx-translate/core';
import {StoreModule} from '@ngrx/store';
import {selectedLegacyOwnersSelector, matchingSelector} from '../../../../store/selectors/matching.selector';

describe('SummaryConfirmationComponent', () => {
  let component: SummaryConfirmationComponent;
  let fixture: ComponentFixture<SummaryConfirmationComponent>;
  let store: MockStore;
  const dialogServiceSpy: Partial<jest.Mocked<QdDialogService>> = {
    open: jest.fn(),
  }

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SummaryConfirmationComponent, TranslateModule.forRoot(), StoreModule.forRoot({})],
      providers: [
        provideMockStore<AppState>({
          initialState: {
            matchingSelection: {
              selectedLegacyOwners: [],
              selectedBusinessPartner: {} as BusinessPartner
            },
            featureFlags: {} as FeatureFlags
          } as AppState
        }),
        {
          provide: QdDialogService,
          useValue: dialogServiceSpy,
        },
      ],
      schemas: [
        CUSTOM_ELEMENTS_SCHEMA
      ],
    })
      .compileComponents();

    fixture = TestBed.createComponent(SummaryConfirmationComponent);
    component = fixture.componentInstance;
    store = TestBed.inject(MockStore);
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should open submit popup on submit', () => {
    component.selectionInfo = undefined;
    component.issueSubmit();
    expect(dialogServiceSpy.open).not.toHaveBeenCalled();
  });

  it('should not open submit popup on submit without selection info', () => {
    component.selectionInfo = {} as SelectionInfo;
    component.issueSubmit();
    expect(dialogServiceSpy.open).toHaveBeenCalledWith(SubmitPopupComponent, {
      dialogSize: QdDialogSize.Small,
      hideCloseHeaderButton: true,
      title: {
        i18n: 'i18n.matchmaking.steps.summary-confirmation.dialog.title',
      },
      data: component.selectionInfo,
    });
  });

  it('should set selection info', () => {
    const matchingSelectionMock = {
      selectedLegacyOwners: [
        {marksAndLicences: 2},
        {marksAndLicences: 3},
      ],
      selectedBusinessPartner: {
        id: 'bp1',
        name: 'Test BP',
        city: 'Cityville',
        addressStreet: 'Teststraße 1',
        country: 'DE',
        zipCode: '12345',
        email: 'bp@test.com',
        phoneNumber: '1234567'
      }
    };
    const originalSelect = store.select.bind(store);
    jest.spyOn(store, 'select').mockImplementation((selector: unknown, ...args: unknown[]) => {
      if (selector === selectedLegacyOwnersSelector) {
        return of(matchingSelectionMock.selectedLegacyOwners);
      }
      if (selector === matchingSelector) {
        return of(matchingSelectionMock);
      }
      return originalSelect(selector as never, ...(args as []));
    });

    fixture = TestBed.createComponent(SummaryConfirmationComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();

    expect(component.selectionInfo).toBeDefined();
    expect(component.selectionInfo!.selectedLegacyOwners).toEqual(matchingSelectionMock.selectedLegacyOwners);
    expect(component.selectionInfo!.selectedBusinessPartner).toEqual(matchingSelectionMock.selectedBusinessPartner);
    expect(component.selectionInfo!.numberOfMarksAndLicences).toBe(5);
  });
});
