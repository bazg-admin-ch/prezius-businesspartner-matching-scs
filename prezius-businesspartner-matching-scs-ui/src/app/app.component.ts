import { Component, InjectionToken, OnInit, inject } from '@angular/core';
import { QdAuthConfigFull, QdAuthenticationService, QdClaims, QdConfigService } from '@quadrel-enterprise-ui/auth';
import { QdDialogAuthSessionEndService, QdShellConfig, QdShellNavigationConfig, QdShellServiceNavigationEnvironment, QdShellModule, QdNotificationsModule } from '@quadrel-enterprise-ui/framework';
import { Router } from '@angular/router';
import { combineLatestWith, map, Observable, startWith } from 'rxjs';
import { Store } from '@ngrx/store';
import { ServiceUrlsResponseDto, ServiceUrlsUIAPIService } from './modules/openapi';
import { FeatureFlags } from './model/feature-flags.model';
import { AppState } from './store/reducers/app.reducer';
import { featureFlagsSelector } from './store/selectors/feature-flags.selector';
import { AsyncPipe } from '@angular/common';

export const WINDOW_LOCATION: InjectionToken<Pick<Location, 'href'>> = new InjectionToken<Pick<Location, 'href'>>(
  'WINDOW_LOCATION',
  {
    providedIn: 'root',
    factory: (): Pick<Location, 'href'> => window.location,
  },
);

@Component({
    selector: 'app-root',
    templateUrl: './app.component.html',
    imports: [
        QdShellModule,
        QdNotificationsModule,
        AsyncPipe,
    ],
})
export class AppComponent implements OnInit {
  private readonly authSupport = inject(QdDialogAuthSessionEndService);
  private readonly qdAuthenticationService = inject(QdAuthenticationService);
  private readonly qdConfigService = inject(QdConfigService);
  private readonly router = inject(Router);
  private readonly serviceUrlsService = inject(ServiceUrlsUIAPIService);
  private readonly windowLocation = inject(WINDOW_LOCATION);
  private readonly store = inject<Store<AppState>>(Store);

  shellConfig$!: Observable<QdShellConfig>;

  ngOnInit(): void {
    this.setShellConfig();
    this.qdAuthenticationService.registerBeforeSessionLogoutHandler(this.authSupport.getLogoutHandler());
  }

  private setShellConfig(): void {
    const featureFlags$: Observable<FeatureFlags> = this.store.select(featureFlagsSelector);

    this.shellConfig$ = this.qdAuthenticationService.getClaims().pipe(
      startWith(null as QdClaims | null),
      combineLatestWith(this.qdConfigService.config$, featureFlags$),
      map(([claims, config, featureFlags]: [QdClaims | null, QdAuthConfigFull, FeatureFlags]): QdShellConfig => ({
        title: { i18n: 'i18n.application.title' },
        hasSearch: false,
        isInternal: true,
        serviceNavigation: {
          languageList: ['de', 'fr', 'it', 'en'],
          isInfoActive: false,
          showLanguages: true,
          showNotifications: true,
          showEportalServices: true,
          showProfile: true,
          pamsEnvironment: config.pamsEnvironment as QdShellServiceNavigationEnvironment,
          pamsAppId: 'APP05778',
        },
        navigation: featureFlags.PREZIUS_3_0
          ? this.createNavigation(claims?.bproles ?? {}, claims?.userroles ?? [])
          : [],
        isFooterSticky: true,
        copyrightInfo: {
          i18n: 'i18n.application.copyrightInfo',
          showYear: true,
        },
      })),
    );
  }

  private createNavigation(bpRoles: { [bpId: string]: string[] }, userroles: string[]): QdShellNavigationConfig[] {
    const isGP: boolean = Object.keys(bpRoles).length > 0;
    const isEMK: boolean = userroles.length > 0;
    const allRoles: string[] = [...userroles, ...Object.values(bpRoles).flat()];
    const hasRole = (role: string): boolean => allRoles.some((r) => r.includes(role));

    const entries: Array<[boolean, QdShellNavigationConfig]> = [
      [true,
        { i18n: 'i18n.navigation.preziusInfo', icon: 'circleInfo', handler: this.serviceUrlHandler('preziusRegisterServiceBaseUrl') }],
      [hasRole('marklicence-application') || hasRole('agreement-application') || hasRole('application'),
        { i18n: 'i18n.navigation.application', icon: 'licenseDraft', handler: this.serviceUrlHandler('preziusApplicationServiceBaseUrl') }],
      [isEMK && hasRole('bpmatching'),
        { i18n: 'i18n.navigation.matchmaking', icon: 'circleArrow', handler: () => {this.router.navigate(['views/matching'])}, isCurrent: true }],
      [(isGP || isEMK) && hasRole('billing'),
        { i18n: 'i18n.navigation.invoices', icon: 'fileText', handler: this.serviceUrlHandler('preziusBillingServiceBaseUrl') }],
      [isEMK && hasRole('reporting'),
        { i18n: 'i18n.navigation.reporting', icon: 'analytics', handler: this.serviceUrlHandler('preziusReportingServiceBaseUrl') }],
      [(isGP || isEMK) && hasRole('order'),
        { i18n: 'i18n.navigation.orders', icon: 'cube', handler: this.serviceUrlHandler('preziusOrderServiceBaseUrl') }],
      [isEMK && hasRole('analysis'),
        { i18n: 'i18n.navigation.protocols', icon: 'task', handler: this.serviceUrlHandler('preziusAnalysisServiceBaseUrl') }],
      [hasRole('auditcase'),
        { i18n: 'i18n.navigation.audit', icon: 'eye', handler: this.serviceUrlHandler('preziusAuditServiceBaseUrl') }],
    ];

    return entries.filter(([visible]: [boolean, QdShellNavigationConfig]) => visible).map(([, item]: [boolean, QdShellNavigationConfig]) => item);
  }

  private serviceUrlHandler(urlKey: keyof ServiceUrlsResponseDto): () => void {
    return (): void => {
      this.serviceUrlsService.uiApiServiceUrlsGet()
        .subscribe((urls: ServiceUrlsResponseDto) => {
          const url: string | undefined = urls[urlKey];
          if (url) {
            this.windowLocation.href = url;
          }
        });
    };
  }
}
