import { Router } from '@angular/router';
import { QdAuthConfigState, QdAuthenticationService, QdClaims, QdConfigService } from '@quadrel-enterprise-ui/auth';
import { EMPTY, Observable, of } from 'rxjs';
import { QdDialogAuthSessionEndService } from '@quadrel-enterprise-ui/framework';
import { FeatureFlagService } from '../services/feature-flag.service';
import { FeatureFlags } from '../model/feature-flags.model';
import { ServiceUrlsUIAPIService } from '../modules/openapi';

export const mockRouter: Partial<Router> = {
  navigate: jest.fn(),
  events: EMPTY,
};

export const fakeAuthenticationService: Partial<QdAuthenticationService> = {
  registerBeforeSessionLogoutHandler: (): void => {},
  getClaims(): Observable<QdClaims> {
    return of({ userroles: [], bproles: {} } as unknown as QdClaims);
  },
};

export const fakeLogoutHandler = () => of();

export const fakeAuthSupportService: Partial<QdDialogAuthSessionEndService> = {
  getLogoutHandler: () => fakeLogoutHandler,
};

export const fakeConfigService: Partial<QdConfigService> = {
  get config$(): Observable<QdAuthConfigState> {
    return of({} as QdAuthConfigState);
  },
};

export const fakeServiceUrlService: Partial<ServiceUrlsUIAPIService> = {
  uiApiServiceUrlsGet: jest.fn().mockReturnValue(of({
    preziusRegisterServiceBaseUrl: 'http://localhost:4290/prezius-register/',
    preziusApplicationServiceBaseUrl: 'http://localhost:4297/prezius-application/',
    preziusBillingServiceBaseUrl: 'http://localhost:4203/prezius-billing/',
    preziusOrderServiceBaseUrl: 'http://localhost:4200/prezius-order/',
    preziusAnalysisServiceBaseUrl: 'http://localhost:4269/prezius-analysis/',
    preziusReportingServiceBaseUrl: 'http://localhost:4206/prezius-reporting/',
    preziusAuditServiceBaseUrl: 'http://localhost:4265/prezius-audit/'
  }))
};

export const buildFakeFeatureFlagService = (ffEnabled: boolean): Partial<FeatureFlagService> => ({
  loadFeatureFlags(): Observable<FeatureFlags> {
    return of({ PREZIUS_3_0: ffEnabled, PREZIUS_TEST_FEATURE_FLAG: false });
  },
});
