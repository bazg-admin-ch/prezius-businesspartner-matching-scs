import {Component, inject} from '@angular/core';
import {Router} from '@angular/router';
import {AppState} from '../../../../store/reducers/app.reducer';
import {Store} from '@ngrx/store';
import {resetState} from '../../../../store/actions/matching.action';
import {DialogRef} from '@angular/cdk/dialog';
import {ServiceUrlsResponseDto, ServiceUrlsUIAPIService} from "../../../../modules/openapi";
import {catchError, map} from "rxjs/operators";
import {firstValueFrom, Observable} from "rxjs";
import { QdDialogModule, QdTextSectionModule, QdButtonModule } from '@quadrel-enterprise-ui/framework';
import { TranslatePipe } from '@ngx-translate/core';

@Component({
    selector: 'app-restart-popup',
    templateUrl: './restart-popup.component.html',
    imports: [
        QdDialogModule,
        QdTextSectionModule,
        QdButtonModule,
        TranslatePipe,
    ],
})
export class RestartPopupComponent {

  readonly router: Router = inject(Router);
  readonly store: Store<AppState> = inject(Store<AppState>);
  readonly dialogRef: DialogRef<string> = inject(DialogRef<string>)
  readonly serviceUrls: ServiceUrlsUIAPIService = inject(ServiceUrlsUIAPIService)

  triggerRestart(requestRestart: boolean): void {
    this.store.dispatch(resetState());
    (requestRestart
      ? this.router.navigate(['views/matching/exchange-business-partners'])
      : this.redirectToRegistrations())
      .then((): void => this.dialogRef.close());
  };

  private redirectToRegistrations(): Promise<boolean> {
    const success: Observable<boolean> = this.serviceUrls.uiApiServiceUrlsGet().pipe(
      map((body: ServiceUrlsResponseDto): boolean => {
        const redirectUrl = `${body.preziusRegisterServiceBaseUrl}/registrations`;
        window.open(redirectUrl, "_self");
        return true;
      }),
      catchError((error: Error): Promise<boolean> => {
        console.error(error);
        return this.router.navigate(['']);
      })
    );

    return firstValueFrom(success);
  }
}
