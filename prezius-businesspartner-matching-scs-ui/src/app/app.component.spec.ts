import { TranslateModule } from '@ngx-translate/core';
import { QdAuthenticationService, QdClaims, QdConfigService } from '@quadrel-enterprise-ui/auth';
import { AppComponent, WINDOW_LOCATION } from './app.component';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { QdDialogAuthSessionEndService, QdShellConfig } from '@quadrel-enterprise-ui/framework';
import { NO_ERRORS_SCHEMA } from '@angular/core';
import {
  fakeAuthenticationService,
  fakeAuthSupportService,
  fakeConfigService,
  fakeServiceUrlService,
  mockRouter,
} from './test/service-mocks';
import { Router } from '@angular/router';
import { provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { ServiceUrlsUIAPIService } from './modules/openapi';
import { firstValueFrom, of } from 'rxjs';
import { MockStore, provideMockStore } from '@ngrx/store/testing';
import { StoreModule } from '@ngrx/store';
import { AppState } from './store/reducers/app.reducer';
import { MatchingSelection } from './model/matching.model';
import { FeatureFlags } from './model/feature-flags.model';
import { featureFlagsSelector } from './store/selectors/feature-flags.selector';
import DoneCallback = jest.DoneCallback;

const enabledFeatureFlags: FeatureFlags = {
  PREZIUS_3_0: true,
  PREZIUS_TEST_FEATURE_FLAG: false,
};

const disabledFeatureFlags: FeatureFlags = {
  PREZIUS_3_0: false,
  PREZIUS_TEST_FEATURE_FLAG: false,
};

const initialState: AppState = {
  featureFlags: enabledFeatureFlags,
  matchingSelection: {} as MatchingSelection,
};

describe('WINDOW_LOCATION', (): void => {
  it('should return the browser location by default', (): void => {
    TestBed.configureTestingModule({});

    const location: Pick<Location, 'href'> = TestBed.inject(WINDOW_LOCATION);

    expect(location).toBe(window.location);
  });
});

const setupTestBed = async (windowLocation: Pick<Location, 'href'>): Promise<void> => {
  await TestBed.configureTestingModule({
    imports: [AppComponent, TranslateModule.forRoot(), StoreModule.forRoot({})],
    providers: [
      provideHttpClient(),
      provideHttpClientTesting(),
      provideMockStore<AppState>({ initialState }),
      { provide: QdDialogAuthSessionEndService, useValue: fakeAuthSupportService },
      { provide: QdAuthenticationService, useValue: fakeAuthenticationService },
      { provide: QdConfigService, useValue: fakeConfigService },
      { provide: Router, useValue: mockRouter },
      { provide: ServiceUrlsUIAPIService, useValue: fakeServiceUrlService },
      { provide: WINDOW_LOCATION, useValue: windowLocation },
    ],
    schemas: [NO_ERRORS_SCHEMA],
  }).compileComponents();
};

describe('AppComponent', (): void => {
  let component: AppComponent;
  let fixture: ComponentFixture<AppComponent>;
  let authenticationService: QdAuthenticationService;
  let store: MockStore<AppState>;
  let windowLocation: Pick<Location, 'href'>;

  const setFeatureFlags = (featureFlags: FeatureFlags): void => {
    store.overrideSelector(featureFlagsSelector, featureFlags);
    store.refreshState();
  };

  beforeEach(async (): Promise<void> => {
    jest.clearAllMocks();
    windowLocation = { href: '' };
    await setupTestBed(windowLocation);
    fixture = TestBed.createComponent(AppComponent);
    component = fixture.componentInstance;
    authenticationService = TestBed.inject(QdAuthenticationService);
    store = TestBed.inject(MockStore);
    setFeatureFlags(enabledFeatureFlags);
  });

  it('should create', (): void => {
    expect(component).toBeTruthy();
  });

  it('should register logout handler on init', (): void => {
    const registerLogoutHandler = jest.spyOn(authenticationService, 'registerBeforeSessionLogoutHandler');

    component.ngOnInit();

    expect(registerLogoutHandler).toHaveBeenCalled();
  });

  it('should set shellConfig$ after ngOnInit', (): void => {
    component.ngOnInit();

    expect(component.shellConfig$).toBeTruthy();
  });

  it('should emit correct base shell config properties', async (): Promise<void> => {
    component.ngOnInit();

    const config: QdShellConfig = await firstValueFrom(component.shellConfig$);

    expect(config.title).toEqual({ i18n: 'i18n.application.title' });
    expect(config.hasSearch).toBe(false);
    expect(config.isInternal).toBe(true);
    expect(config.isFooterSticky).toBe(true);
    expect(config.serviceNavigation?.isInfoActive).toBe(false);
    expect(config.serviceNavigation?.showLanguages).toBe(true);
    expect(config.serviceNavigation?.showNotifications).toBe(true);
    expect(config.serviceNavigation?.showEportalServices).toBe(true);
    expect(config.serviceNavigation?.showProfile).toBe(true);
    expect(config.serviceNavigation?.languageList).toEqual(['de', 'fr', 'it', 'en']);
  });

  it('should show always preziusInfo', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: [], bproles: {} } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      expect(config.navigation).toHaveLength(1);
      expect(config.navigation![0].i18n).toBe('i18n.navigation.preziusInfo');
      expect(config.navigation![0].icon).toBe('circleInfo');
      done();
    });
  });

  it('should show Reporting for EMK with prezius_@reporting_#read role', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: ['prezius_@reporting_#read'], bproles: {} } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      const reportingItem = config.navigation?.find((navigationItem) => navigationItem.i18n === 'i18n.navigation.reporting');
      expect(reportingItem).toBeTruthy();
      expect(reportingItem?.icon).toBe('analytics');
      done();
    });
  });

  it('should show Order for GP with prezius_@order_#read role in bproles', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: [], bproles: { bp1: ['prezius_@order_#read'] } } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      const orderItem = config.navigation?.find((navigationItem) => navigationItem.i18n === 'i18n.navigation.orders');
      expect(orderItem).toBeTruthy();
      expect(orderItem?.icon).toBe('cube');
      done();
    });
  });

  it('should show Order for EMK with prezius_@order_#read role', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: ['prezius_@order_#read'], bproles: {} } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      const orderItem = config.navigation?.find((navigationItem) => navigationItem.i18n === 'i18n.navigation.orders');
      expect(orderItem).toBeTruthy();
      expect(orderItem?.icon).toBe('cube');
      done();
    });
  });

  it('should show Application for EMK with prezius_@marklicence-application_#read role', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: ['prezius_@marklicence-application_#read'], bproles: {} } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      const applicationItem = config.navigation?.find((navigationItem) => navigationItem.i18n === 'i18n.navigation.application');
      expect(applicationItem).toBeTruthy();
      expect(applicationItem?.icon).toBe('licenseDraft');
      done();
    });
  });

  it('should show Application for EMK with prezius_@agreement-application_#read role (OR condition)', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: ['prezius_@agreement-application_#read'], bproles: {} } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      expect(config.navigation?.some((navigationItem) => navigationItem.i18n === 'i18n.navigation.application')).toBeTruthy();
      done();
    });
  });

  it('should show Application for GP with prezius_@application_#read role', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: [], bproles: { bp1: ['prezius_@application_#read'] } } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      const applicationItem = config.navigation?.find((navigationItem) => navigationItem.i18n === 'i18n.navigation.application');
      expect(applicationItem).toBeTruthy();
      expect(applicationItem?.icon).toBe('licenseDraft');
      done();
    });
  });

  it('should show Billing for GP with prezius_@billing_#read role', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: [], bproles: { bp1: ['prezius_@billing_#read'] } } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      const invoiceItem = config.navigation?.find((navigationItem) => navigationItem.i18n === 'i18n.navigation.invoices');
      expect(invoiceItem).toBeTruthy();
      expect(invoiceItem?.icon).toBe('fileText');
      done();
    });
  });

  it('should show Billing for EMK with prezius_@billing_#read role', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: ['prezius_@billing_#read'], bproles: {} } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      const invoiceItem = config.navigation?.find((navigationItem) => navigationItem.i18n === 'i18n.navigation.invoices');
      expect(invoiceItem).toBeTruthy();
      expect(invoiceItem?.icon).toBe('fileText');
      done();
    });
  });

  it('should show Matchmaking only for EMK with prezius_@bpmatching_#read role', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: ['prezius_@bpmatching_#read'], bproles: {} } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      const matchmakingItem = config.navigation?.find((navigationItem) => navigationItem.i18n === 'i18n.navigation.matchmaking');
      expect(matchmakingItem).toBeTruthy();
      expect(matchmakingItem?.icon).toBe('circleArrow');
      done();
    });
  });

  it('should not show Matchmaking for GP-only (prezius_@bpmatching_#read only in bproles)', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: [], bproles: { bp1: ['prezius_@bpmatching_#read'] } } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      expect(config.navigation?.some((navigationItem) => navigationItem.i18n === 'i18n.navigation.matchmaking')).toBeFalsy();
      done();
    });
  });

  it('should show Analysis only for EMK with prezius_@analysis_#read role', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: ['prezius_@analysis_#read'], bproles: {} } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      const analysisItem = config.navigation?.find((navigationItem) => navigationItem.i18n === 'i18n.navigation.protocols');
      expect(analysisItem).toBeTruthy();
      expect(analysisItem?.icon).toBe('task');
      done();
    });
  });

  it('should show Audit for EMK with prezius_@auditcase_#read role', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: ['prezius_@auditcase_#read'], bproles: {} } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      const auditItem = config.navigation?.find((navigationItem) => navigationItem.i18n === 'i18n.navigation.audit');
      expect(auditItem).toBeTruthy();
      expect(auditItem?.icon).toBe('eye');
      done();
    });
  });

  it('should show Audit for GP with prezius_@auditcase_#read role in bproles', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: [], bproles: { bp1: ['prezius_@auditcase_#read'] } } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      const auditItem = config.navigation?.find((navigationItem) => navigationItem.i18n === 'i18n.navigation.audit');
      expect(auditItem).toBeTruthy();
      expect(auditItem?.icon).toBe('eye');
      done();
    });
  });

  it('should not show Reporting and Analysis for GP-only', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({ userroles: [], bproles: { bp1: ['prezius_@reporting_#read', 'prezius_@analysis_#read'] } } as unknown as QdClaims),
    );
    component.ngOnInit();

    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      expect(config.navigation?.some((navigationItem) => navigationItem.i18n === 'i18n.navigation.reporting')).toBeFalsy();
      expect(config.navigation?.some((navigationItem) => navigationItem.i18n === 'i18n.navigation.protocols')).toBeFalsy();
      done();
    });
  });

  it('should show all 8 items for EMK with all roles present', (done: DoneCallback): void => {
    jest.spyOn(authenticationService, 'getClaims').mockReturnValue(
      of({
        userroles: [
          'prezius_@marklicence-application_#read',
          'prezius_@bpmatching_#read',
          'prezius_@billing_#read',
          'prezius_@reporting_#read',
          'prezius_@order_#read',
          'prezius_@analysis_#read',
          'prezius_@auditcase_#read',
        ],
        bproles: {},
      } as unknown as QdClaims),
    );

    component.ngOnInit();
    component.shellConfig$.subscribe((config: QdShellConfig): void => {
      expect(config.navigation).toHaveLength(8);

      const expectedNavigation = [
        { i18n: 'i18n.navigation.preziusInfo', icon: 'circleInfo', url: 'http://localhost:4290/prezius-register/' },
        { i18n: 'i18n.navigation.application', icon: 'licenseDraft', url: 'http://localhost:4297/prezius-application/' },
        { i18n: 'i18n.navigation.matchmaking', icon: 'circleArrow', url: null, isCurrent: true },
        { i18n: 'i18n.navigation.invoices', icon: 'fileText', url: 'http://localhost:4203/prezius-billing/' },
        { i18n: 'i18n.navigation.reporting', icon: 'analytics', url: 'http://localhost:4206/prezius-reporting/' },
        { i18n: 'i18n.navigation.orders', icon: 'cube', url: 'http://localhost:4200/prezius-order/' },
        { i18n: 'i18n.navigation.protocols', icon: 'task', url: 'http://localhost:4269/prezius-analysis/' },
        { i18n: 'i18n.navigation.audit', icon: 'eye', url: 'http://localhost:4265/prezius-audit/' },
      ];

      expectedNavigation.forEach((expected, index): void => {
        const actual = config.navigation![index];
        expect(actual.i18n).toBe(expected.i18n);
        expect(actual.icon).toBe(expected.icon);
        expect(actual.isCurrent).toBe(expected.isCurrent);
        actual.handler();
        if (expected.url !== null) {
          expect(windowLocation.href).toBe(expected.url);
        } else {
          expect(mockRouter.navigate).toHaveBeenCalledWith(['views/matching']);
        }
      });

      done();
    });
  });

  it('should use feature flags from the store selector', async (): Promise<void> => {
    setFeatureFlags(disabledFeatureFlags);
    component.ngOnInit();

    const config: QdShellConfig = await firstValueFrom(component.shellConfig$);

    expect(config.navigation).toHaveLength(0);
  });

  describe('with feature flag PREZIUS_3_0 disabled', (): void => {
    beforeEach((): void => {
      setFeatureFlags(disabledFeatureFlags);
    });

    it('should emit empty array when feature flag PREZIUS_3_0 is disabled', async (): Promise<void> => {
      component.ngOnInit();

      const config: QdShellConfig = await firstValueFrom(component.shellConfig$);

      expect(config.navigation).toHaveLength(0);
    });
  });
});
