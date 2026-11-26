import {Component, inject, viewChild} from '@angular/core';
import { QdPageConfig, QdPageInfoBannerConfig, QdPageStepConfig, QdPageModule, QdPageStepperComponent, QdPageStepComponent } from '@quadrel-enterprise-ui/framework';
import {Router} from '@angular/router';
import {SummaryConfirmationComponent} from './steps/summary-confirmation/summary-confirmation.component';
import {SelectionInfo} from '../../model/matching.model';
import {TranslateService} from '@ngx-translate/core';
import { LegacyBusinessOwnersComponent } from './steps/legacy-business-owners/legacy-business-owners.component';
import { DatahubBusinessPartnersComponent } from './steps/datahub-business-owners/datahub-business-partners.component';

@Component({
    selector: 'app-unmatched-overview',
    templateUrl: './unmatched-overview.component.html',
    imports: [
        QdPageModule,
        QdPageStepperComponent,
        QdPageStepComponent,
        LegacyBusinessOwnersComponent,
        DatahubBusinessPartnersComponent,
        SummaryConfirmationComponent,
    ],
})
export class UnmatchedOverviewComponent {
  pageConfig: QdPageConfig;
  legacyBusinessOwnersStepConfig: QdPageStepConfig;
  datahubStepConfig: QdPageStepConfig;
  summaryStepConfig: QdPageStepConfig;
  warningConfig?: QdPageInfoBannerConfig;

  readonly summaryConfirmationComponent = viewChild.required(SummaryConfirmationComponent);

  private readonly router: Router = inject(Router);
  private readonly translate: TranslateService = inject(TranslateService);

  constructor() {
    this.pageConfig = {
      title: {
        i18n: 'i18n.matchmaking.overview.title'
      },
      pageType: 'create',
      pageTypeConfig: {
        cancel: {
          handler: (): Promise<boolean> => this.router.navigate(['views/matching'])
        },
        submit: {
          handler: (): void => this.summaryConfirmationComponent().issueSubmit()
        }
      }
    };
    this.legacyBusinessOwnersStepConfig = {
      label: {
        i18n: 'i18n.matchmaking.steps.business-owner.title'
      }
    };
    this.datahubStepConfig = {
      label: {
        i18n: 'i18n.matchmaking.steps.datahub.title'
      }
    };
    this.summaryStepConfig = {
      label: {
        i18n: 'i18n.matchmaking.steps.summary.title'
      }
    };
  }

  receiveSelectionInfo($event: SelectionInfo): void {
    const translation: string = $event.numberOfMarksAndLicences === 1
      ? this.translate.instant('i18n.matchmaking.steps.summary-confirmation.warning.message-singular', $event)
      : this.translate.instant('i18n.matchmaking.steps.summary-confirmation.warning.message-plural', $event);
    this.warningConfig = {
      state: 'warning',
      title: {i18n: 'Warning'},
      i18n: translation,
    };
  }
}
