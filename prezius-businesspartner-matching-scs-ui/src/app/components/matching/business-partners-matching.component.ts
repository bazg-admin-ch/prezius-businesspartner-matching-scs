import { Component, inject } from '@angular/core';
import {Store} from '@ngrx/store';
import {AppState} from '../../store/reducers/app.reducer';
import {Observable} from 'rxjs';
import {featureFlags} from '../../store/selectors/feature-flags.selector';
import {map} from 'rxjs/operators';
import { QdPageConfig, QdPageModule } from '@quadrel-enterprise-ui/framework';
import {Router} from '@angular/router';

@Component({
    selector: 'app-business-partners-matching',
    templateUrl: './business-partners-matching.component.html',
    imports: [QdPageModule],
})
export class BusinessPartnersMatchingComponent {
  readonly router = inject(Router);

  testFeatureFlagEnabled$: Observable<boolean>;
  pageConfig: QdPageConfig;

  constructor() {
    const store = inject<Store<AppState>>(Store);

    this.testFeatureFlagEnabled$ = store.select(featureFlags).pipe(map((featureFlags) => featureFlags?.PREZIUS_TEST_FEATURE_FLAG));
    this.pageConfig = {
      pageTypeConfig: {
        customActions: [
          {
            label: {
              i18n: 'i18n.matchmaking.landing.start-matchmaking'
            },
            handler: () => this.router.navigate(['views/matching/exchange-business-partners'])
          }
        ]
      },
      pageType: 'custom',
      title: {
        i18n: 'i18n.matchmaking.title'
      }
    };
  }

}
