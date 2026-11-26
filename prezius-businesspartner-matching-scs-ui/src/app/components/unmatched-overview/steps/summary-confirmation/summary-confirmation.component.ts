import {Component, inject, output} from '@angular/core';
import { QD_TABLE_DATA_RESOLVER_TOKEN, QdContactData, QdDialogService, QdDialogSize, QdSectionConfig, QdTableConfig, QdTableDataRow, QdSectionModule, QdTableModule, QdContactCardModule } from '@quadrel-enterprise-ui/framework';
import {Store} from '@ngrx/store';
import {AppState} from '../../../../store/reducers/app.reducer';
import {BehaviorSubject, filter} from 'rxjs';
import {LegacyBusinessOwnersSummaryResolverService} from './legacy-business-owners-summary-resolver.service';
import {matchingSelector} from '../../../../store/selectors/matching.selector';
import {LegacyOwner, MatchingSelection, SelectionInfo} from '../../../../model/matching.model';
import {SubmitPopupComponent} from '../../popups/submit-popup/submit-popup.component';
import {LegacyOwnerDetailsPopupComponent} from '../../popups/legacy-owner-details-popup/legacy-owner-details-popup.component';
import {TranslateService} from '@ngx-translate/core';

export type ownerColumns = 'name' | 'street' | 'city' | 'country' | 'marksAndLicences';

@Component({
  selector: 'app-summary-confirmation',
  templateUrl: './summary-confirmation.component.html',
  providers: [
    {
      provide: QD_TABLE_DATA_RESOLVER_TOKEN,
      useClass: LegacyBusinessOwnersSummaryResolverService
    }
  ],
  imports: [
    QdSectionModule,
    QdTableModule,
    QdContactCardModule,
  ],
})
export class SummaryConfirmationComponent {
  readonly selectionEmitter = output<SelectionInfo>();

  tableConfig: QdTableConfig<ownerColumns>;
  selectedLegacyOwnersSectionConfig: QdSectionConfig;
  selectedBusinessPartnerSectionConfig: QdSectionConfig;
  refreshTable$: BehaviorSubject<number> = new BehaviorSubject(0);
  selectionInfo?: SelectionInfo;
  selectedBusinessPartner?: QdContactData;

  private readonly dialogService: QdDialogService = inject(QdDialogService);
  private readonly store: Store<AppState> = inject(Store<AppState>);
  private readonly translate: TranslateService = inject(TranslateService);

  constructor() {
    this.selectedLegacyOwnersSectionConfig = {
      title: {
        i18n: 'i18n.matchmaking.steps.summary-confirmation.section.legacy-owners.title'
      }
    };
    this.selectedBusinessPartnerSectionConfig = {
      title: {
        i18n: 'i18n.matchmaking.steps.summary-confirmation.section.business-partner.title'
      }
    };
    this.tableConfig = {
      columns: [
        {
          column: 'name',
          type: 'text'
        },
        {
          column: 'street',
          type: 'text'
        },
        {
          column: 'city',
          type: 'text'
        },
        {
          column: 'country',
          type: 'text'
        },
        {
          column: 'marksAndLicences',
          type: 'text'
        },
      ],
      i18ns: 'i18n.matchmaking.steps.summary-confirmation.table.headers',
      whichColumnFillsWidth: 'harmonized',
      refresh: this.refreshTable$,
      emptyStateView: {
        action: false,
      },
      primaryAction: {
        handler: (data: { rowData: QdTableDataRow<ownerColumns>; index: number }) => {
          this.displayDetails(data)
        }
      },
    };
    this.store.select(matchingSelector).pipe(
      filter(
        (matchingSelection: MatchingSelection): matchingSelection is MatchingSelection =>
          matchingSelection?.selectedLegacyOwners &&
          matchingSelection.selectedLegacyOwners.length > 0 &&
          matchingSelection.selectedBusinessPartner &&
          Object.keys(matchingSelection.selectedBusinessPartner).length > 0
      ))
      .subscribe((matchingSelection: MatchingSelection): void => {
        this.selectedBusinessPartner = {
          address: {
            city: matchingSelection.selectedBusinessPartner.city,
            street: matchingSelection.selectedBusinessPartner.addressStreet,
            countryCode: matchingSelection.selectedBusinessPartner.country,
            postalCode: matchingSelection.selectedBusinessPartner.zipCode
          },
          businessPartnerId: matchingSelection.selectedBusinessPartner.id,
          companyName: matchingSelection.selectedBusinessPartner.name,
          contactFunction: {i18n: 'i18n.matchmaking.steps.summary-confirmation.contact.header'},
          emailAddress: matchingSelection.selectedBusinessPartner.email,
          phoneNumber: matchingSelection.selectedBusinessPartner.phoneNumber,
        }
        this.selectionInfo = {
          ...matchingSelection,
          numberOfMarksAndLicences: matchingSelection.selectedLegacyOwners
            .map((value: LegacyOwner): number => value.marksAndLicences)
            .reduce((sum: number, currentValue: number): number => sum + currentValue, 0)
        };
        this.selectionEmitter.emit(this.selectionInfo);
      });
  }

  issueSubmit(): void {
    if (!this.selectionInfo) {
      return;
    }
    this.dialogService.open(SubmitPopupComponent, {
      dialogSize: QdDialogSize.Small,
      hideCloseHeaderButton: true,
      title: {
        i18n: 'i18n.matchmaking.steps.summary-confirmation.dialog.title',
      },
      data: this.selectionInfo,
    });
  }

  private displayDetails(data: { rowData: QdTableDataRow<ownerColumns>; index: number }) {
    this.dialogService.open(LegacyOwnerDetailsPopupComponent, {
      dialogSize: QdDialogSize.Default,
      hideCloseHeaderButton: false,
      title: {
        i18n: this.translate.instant('i18n.matchmaking.steps.business-owner.details.popup.name', (data.rowData as LegacyOwner)),
      },
      data: data.rowData,
    });
  }
}
