import {Component, inject, OnInit} from '@angular/core';
import {DialogRef} from '@angular/cdk/dialog';
import { TranslateService, TranslatePipe } from '@ngx-translate/core';
import { QdDialogService, QdDialogSize, QdDialogModule, QdTextSectionModule, QdButtonModule } from '@quadrel-enterprise-ui/framework';
import {RestartPopupComponent} from '../restart-popup/restart-popup.component';
import {Store} from '@ngrx/store';
import {AppState} from '../../../../store/reducers/app.reducer';
import {submitMatching} from '../../../../store/actions/matching.action';

@Component({
    selector: 'app-submit-popup',
    templateUrl: './submit-popup.component.html',
    imports: [
        QdDialogModule,
        QdTextSectionModule,
        QdButtonModule,
        TranslatePipe,
    ],
})
export class SubmitPopupComponent implements OnInit {

  text: string = '';

  private readonly dialogRef: DialogRef<string> = inject(DialogRef<string>);
  private readonly translate: TranslateService = inject(TranslateService);
  private readonly dialogService: QdDialogService = inject(QdDialogService);
  private readonly store: Store<AppState> = inject(Store);

  ngOnInit(): void {
    this.text = this.dialogRef.config.data.numberOfMarksAndLicences === 1
      ? this.translate.instant('i18n.matchmaking.steps.summary-confirmation.warning.message-singular', this.dialogRef.config.data)
      : this.translate.instant('i18n.matchmaking.steps.summary-confirmation.warning.message-plural', this.dialogRef.config.data);
  }

  cancel(): void {
    this.dialogRef.close();
  }

  confirm(): void {
    this.store.dispatch(submitMatching({
      payload: this.dialogRef.config.data,
      failCallback: (): void => this.uploadFailed(),
      successCallback: (): void => this.uploadSuccessful(),
    }));
  }

  private uploadSuccessful(): void {
    this.dialogService.open(RestartPopupComponent, {
      dialogSize: QdDialogSize.Small,
      hideCloseHeaderButton: true,
      title: {
        i18n: 'i18n.matchmaking.steps.summary-confirmation.dialog.title',
      }
    });
    this.dialogRef.close();
  }

  private uploadFailed(): void {
    this.dialogRef.close();
  }

}
