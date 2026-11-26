import {NgModule} from '@angular/core';
import {RouterModule, Routes} from '@angular/router';
import {QdApplicationRoleFilter, QdAuthorizationGuard} from '@quadrel-enterprise-ui/auth';
import {ForbiddenPageComponent} from './components/forbidden-page/forbidden-page.component';
import {LayoutComponent} from './components/layout/layout.component';
import {BusinessPartnersMatchingComponent} from './components/matching/business-partners-matching.component';
import {authConfig} from '../environments/environment';
import {UnmatchedOverviewComponent} from './components/unmatched-overview/unmatched-overview.component';

const routes: Routes = [
  {
    path: 'Forbidden',
    component: ForbiddenPageComponent,
  },
  {
    path: '',
    pathMatch: 'full',
    redirectTo: 'views/matching',
  },
  {
    path: '',
    component: LayoutComponent,
    canActivate: [QdAuthorizationGuard],
    data: {
      roleFilter: [
        QdApplicationRoleFilter.hasRole({
          system: authConfig.systemName,
          resource: 'bpmatching',
          operation: 'update',
        }),
      ],
    },
    children: [
      {
        path: 'views/matching',
        component: BusinessPartnersMatchingComponent,
        data: {
          isHome: true,
        },
      },
      {
        path: 'views/matching/exchange-business-partners',
        component: UnmatchedOverviewComponent,
        data: {
          isHome: true,
        },
      },
    ],
  },
  {
    path: '**',
    redirectTo: 'views/matching',
  },
];

@NgModule({
  imports: [RouterModule.forRoot(routes, {onSameUrlNavigation: 'reload'})],
  exports: [RouterModule],
})
export class AppRoutingModule {
}
