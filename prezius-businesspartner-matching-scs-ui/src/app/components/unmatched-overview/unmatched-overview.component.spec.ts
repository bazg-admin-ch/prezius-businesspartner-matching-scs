import {ComponentFixture, TestBed} from '@angular/core/testing';

import {UnmatchedOverviewComponent} from './unmatched-overview.component';
import {TranslateNoOpLoader, TranslateLoader, TranslateModule, TranslateService} from '@ngx-translate/core';
import {QdMockFrameworkModule} from '@quadrel-enterprise-ui/framework';
import {LegacyBusinessOwnersComponent} from './steps/legacy-business-owners/legacy-business-owners.component';
import {DatahubBusinessPartnersComponent} from './steps/datahub-business-owners/datahub-business-partners.component';
import {SummaryConfirmationComponent} from './steps/summary-confirmation/summary-confirmation.component';
import {SelectionInfo} from '../../model/matching.model';
import {CUSTOM_ELEMENTS_SCHEMA} from '@angular/core';
import {provideMockStore} from '@ngrx/store/testing';
import {StoreModule} from '@ngrx/store';
import {provideHttpClient} from '@angular/common/http';
import {provideHttpClientTesting} from '@angular/common/http/testing';
import {AppState} from '../../store/reducers/app.reducer';

describe('UnmatchedOverviewComponent', (): void => {
  let component: UnmatchedOverviewComponent;
  let fixture: ComponentFixture<UnmatchedOverviewComponent>;
  let translate: TranslateService;

  beforeEach(async (): Promise<void> => {
    await TestBed.configureTestingModule({
      imports: [
        UnmatchedOverviewComponent,
        LegacyBusinessOwnersComponent,
        DatahubBusinessPartnersComponent,
        SummaryConfirmationComponent,
        TranslateModule.forRoot({
          loader: {provide: TranslateLoader, useClass: TranslateNoOpLoader},
        }),
        QdMockFrameworkModule,
        StoreModule.forRoot({}),
      ],
      providers: [
        TranslateService,
        provideMockStore<AppState>(),
        provideHttpClient(),
        provideHttpClientTesting(),
      ],
      schemas: [CUSTOM_ELEMENTS_SCHEMA],
    }).compileComponents();

    fixture = TestBed.createComponent(UnmatchedOverviewComponent);
    component = fixture.componentInstance;
    translate = TestBed.inject(TranslateService);
    fixture.detectChanges();
  });

  it('should create', (): void => {
    expect(component).toBeTruthy();
  });

  it('should update the warning info with single selection text when receiving the selection info', (): void => {
    const selectionInfo = {numberOfMarksAndLicences: 1} as SelectionInfo;
    jest.spyOn(translate, 'instant').mockReturnValue('singluar-translation');

    component.receiveSelectionInfo(selectionInfo);

    expect(component.warningConfig).toStrictEqual({
      state: 'warning',
      title: {i18n: 'Warning'},
      i18n: 'singluar-translation',
    });
  });

  it('should update the warning info with multi selection text when receiving the selection info', (): void => {
    const selectionInfo = {numberOfMarksAndLicences: 2} as SelectionInfo;
    jest.spyOn(translate, 'instant').mockReturnValue('plural-translation');

    component.receiveSelectionInfo(selectionInfo);


    expect(component.warningConfig).toStrictEqual({
      state: 'warning',
      title: {i18n: 'Warning'},
      i18n: 'plural-translation',
    });
  });
});
