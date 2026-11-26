import {NgModule} from '@angular/core';
import {CommonModule} from '@angular/common';
import {ForbiddenPageComponent} from './forbidden-page/forbidden-page.component';
import {BusinessPartnersMatchingComponent} from './matching/business-partners-matching.component';
import {LayoutComponent} from './layout/layout.component';
import {RouteReuseStrategy, RouterOutlet} from '@angular/router';
import {UnmatchedOverviewComponent} from './unmatched-overview/unmatched-overview.component';
import {QdFrameworkModule} from '@quadrel-enterprise-ui/framework';
import {LegacyBusinessOwnersComponent} from './unmatched-overview/steps/legacy-business-owners/legacy-business-owners.component';
import {DatahubBusinessPartnersComponent} from './unmatched-overview/steps/datahub-business-owners/datahub-business-partners.component';
import {SummaryConfirmationComponent} from './unmatched-overview/steps/summary-confirmation/summary-confirmation.component';
import {SubmitPopupComponent} from './unmatched-overview/popups/submit-popup/submit-popup.component';
import {RestartPopupComponent} from './unmatched-overview/popups/restart-popup/restart-popup.component';
import {TranslateModule} from '@ngx-translate/core';
import {MatchingRouteStrategy} from './unmatched-overview/matching-route-strategy';
import {LegacyOwnerDetailsPopupComponent} from './unmatched-overview/popups/legacy-owner-details-popup/legacy-owner-details-popup.component';
import {BusinessPartnerDetailsPopupComponent} from './unmatched-overview/popups/business-partner-details-popup/business-partner-details-popup.component';
import {ToRegistrationTypePipe} from './pipes/registration-type.pipe';

@NgModule({
    imports: [CommonModule, ForbiddenPageComponent, RouterOutlet, QdFrameworkModule, TranslateModule, ToRegistrationTypePipe, BusinessPartnersMatchingComponent,
        LayoutComponent,
        UnmatchedOverviewComponent,
        LegacyBusinessOwnersComponent,
        DatahubBusinessPartnersComponent,
        SummaryConfirmationComponent,
        SubmitPopupComponent,
        RestartPopupComponent,
        LegacyOwnerDetailsPopupComponent,
        BusinessPartnerDetailsPopupComponent],
    providers: [
        ToRegistrationTypePipe,
        { provide: RouteReuseStrategy, useClass: MatchingRouteStrategy }
    ]
})
export class CoreModule {
}
