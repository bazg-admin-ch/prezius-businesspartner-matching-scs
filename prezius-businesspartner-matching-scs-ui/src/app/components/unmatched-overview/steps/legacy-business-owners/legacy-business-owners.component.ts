import {Component, inject} from '@angular/core';
import { QD_TABLE_DATA_RESOLVER_TOKEN, QdDialogService, QdDialogSize, QdFilterConfigData, QdSectionConfig, QdTableConfig, QdTableDataRow, QdTableSelectedRows, QdSectionModule, QdTableModule } from '@quadrel-enterprise-ui/framework';
import {LegacyOwner} from '../../../../model/matching.model';
import {Store} from '@ngrx/store';
import {updateSelectedLegacyOwners} from '../../../../store/actions/matching.action';
import {AppState} from '../../../../store/reducers/app.reducer';
import {LegacyBusinessOwnersDataResolverService} from './legacy-business-owners-resolver.service';
import {BehaviorSubject} from 'rxjs';
import {LegacyOwnerDetailsPopupComponent} from '../../popups/legacy-owner-details-popup/legacy-owner-details-popup.component';
import {TranslateService} from '@ngx-translate/core';
import { AsyncPipe } from '@angular/common';

export type ownerColumns = 'name' | 'street' | 'city' | 'country' | 'marksAndLicences';

@Component({
    selector: 'app-legacy-business-owners',
    providers: [
        {
            provide: QD_TABLE_DATA_RESOLVER_TOKEN,
            useClass: LegacyBusinessOwnersDataResolverService
        }
    ],
    templateUrl: './legacy-business-owners.component.html',
    imports: [
        QdSectionModule,
        QdTableModule,
        AsyncPipe,
    ],
})
export class LegacyBusinessOwnersComponent {
  tableConfig: QdTableConfig<ownerColumns>;
  sectionConfig: QdSectionConfig;
  filterData$: BehaviorSubject<QdFilterConfigData>;
  refreshTable$: BehaviorSubject<number> = new BehaviorSubject(0);

  private readonly dialogService: QdDialogService = inject(QdDialogService);
  private readonly store: Store<AppState> = inject(Store<AppState>);
  private readonly translate: TranslateService = inject(TranslateService);

  constructor() {
    this.sectionConfig = {
      title: {
        i18n: 'i18n.matchmaking.steps.business-owner.section.title'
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
      i18ns: 'i18n.matchmaking.steps.business-owner.table.headers',
      whichColumnFillsWidth: 'harmonized',
      selection: {
        type: 'multiSelect'
      },
      trackRowBy: row => (row as unknown as LegacyOwner).id,
      refresh: this.refreshTable$,
      emptyStateView: {
        action: false,
      },
      secondaryActions: [
        {
          type: 'view',
          handler: (data: { rowData: QdTableDataRow<ownerColumns>; index: number }) => {
            this.displayDetails(data)
          },
        }
      ],
      pagination: {
        pageSizeDefault: 10,
        hasFirstLastPageNavigation: true,
        pageSizes: [5, 10, 20, 50],
      },
    } as QdTableConfig<ownerColumns>;
    this.filterData$ = new BehaviorSubject({
      categories: [
        {
          type: 'freeText',
          category: 'name',
          i18n: 'i18n.matchmaking.steps.business-owner.table.filters.name',
          items: []
        },
        {
          type: 'freeText',
          category: 'addressStreet',
          i18n: 'i18n.matchmaking.steps.business-owner.table.filters.street',
          items: []
        },
        {
          type: 'freeText',
          category: 'city',
          i18n: 'i18n.matchmaking.steps.business-owner.table.filters.city',
          items: []
        },
        {
          type: 'freeText',
          category: 'country',
          i18n: 'i18n.matchmaking.steps.business-owner.table.filters.country',
          items: []
        },
        {
          type: 'freeText',
          category: 'number',
          i18n: 'i18n.matchmaking.steps.business-owner.table.filters.number',
          items: []
        },
      ],
      connectWithRouter: false,
    } as QdFilterConfigData);
  }

  updateSelectedLegacyOwnersState($event: QdTableSelectedRows<ownerColumns>): void {
    this.store.dispatch(updateSelectedLegacyOwners({
      selectedLegacyOwners: $event.map(value => value as unknown as LegacyOwner)
    }));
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
