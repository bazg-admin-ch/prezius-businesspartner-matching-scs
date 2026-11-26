import { enableProdMode, importProvidersFrom, provideZoneChangeDetection } from '@angular/core';
import { appSetup, appEnvironment, backendServiceEndpointWithoutTrailingSlash, authConfig } from './environments/environment';
import { provideQdLanguage } from '@quadrel-enterprise-ui/language';
import { APP_ENVIRONMENT, QdFrameworkModule } from '@quadrel-enterprise-ui/framework';
import { BASE_PATH } from './app/modules/openapi';
import { provideHttpClient, withInterceptorsFromDi } from '@angular/common/http';
import { BrowserModule, bootstrapApplication } from '@angular/platform-browser';
import { AppRoutingModule } from './app/app-routing.module';
import { ReactiveFormsModule } from '@angular/forms';
import { QdAuthModule } from '@quadrel-enterprise-ui/auth';
import { CoreModule } from './app/components/core.module';
import { StoreModule } from '@ngrx/store';
import { featureFlagsReducer } from './app/store/reducers/feature-flags.reducer';
import { matchingReducer } from './app/store/reducers/matching.reducer';
import { EffectsModule } from '@ngrx/effects';
import { FeatureFlagEffect } from './app/store/effects/feature-flag.effect';
import { SubmitMatchingEffect } from './app/store/effects/submit-matching.effect';
import { AppComponent } from './app/app.component';

if (appSetup.production) {
  enableProdMode();
}

bootstrapApplication(AppComponent, {
  providers: [
    provideZoneChangeDetection(),
    provideQdLanguage(),
    importProvidersFrom(
      BrowserModule,
      AppRoutingModule,
      ReactiveFormsModule,
      QdAuthModule.forRoot(appSetup, authConfig),
      QdFrameworkModule.forRoot(appEnvironment),
      CoreModule,
      StoreModule.forRoot({
        featureFlags: featureFlagsReducer,
        matchingSelection: matchingReducer,
      }),
      EffectsModule.forRoot([FeatureFlagEffect, SubmitMatchingEffect]),
    ),
    {
      provide: APP_ENVIRONMENT,
      useValue: appEnvironment,
    },
    {
      provide: BASE_PATH,
      useValue: backendServiceEndpointWithoutTrailingSlash,
    },
    provideHttpClient(withInterceptorsFromDi()),
  ],
}).catch((err: unknown): void => console.error(err));
