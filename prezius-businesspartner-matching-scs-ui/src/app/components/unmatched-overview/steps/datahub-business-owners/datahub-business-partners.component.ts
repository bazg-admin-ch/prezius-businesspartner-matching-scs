import {Component, inject} from '@angular/core';
import { QD_TABLE_DATA_RESOLVER_TOKEN, QdDialogService, QdDialogSize, QdFilterConfigData, QdSectionConfig, QdTableConfig, QdTableDataRow, QdTableSelectedRows, QdSectionModule, QdTableModule } from '@quadrel-enterprise-ui/framework';
import {Store} from '@ngrx/store';
import {AppState} from '../../../../store/reducers/app.reducer';
import {updateSelectedBusinessPartner} from '../../../../store/actions/matching.action';
import {BusinessPartner} from '../../../../model/matching.model';
import {BehaviorSubject} from 'rxjs';
import {DatahubBusinessPartnersDataResolverService} from './datahub-business-partners-resolver.service';
import {BusinessPartnerDetailsPopupComponent} from '../../popups/business-partner-details-popup/business-partner-details-popup.component';
import {TranslateService} from '@ngx-translate/core';
import { AsyncPipe } from '@angular/common';

export type ownerColumns = 'name' | 'addressStreet' | 'city' | 'country';

@Component({
  selector: 'app-datahub-business-owners',
  providers: [
    {
        provide: QD_TABLE_DATA_RESOLVER_TOKEN,
        useClass: DatahubBusinessPartnersDataResolverService,
    }
  ],
  templateUrl: './datahub-business-partners.component.html',
  imports: [QdSectionModule, QdTableModule, AsyncPipe]
})
export class DatahubBusinessPartnersComponent {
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
        i18n: 'i18n.matchmaking.steps.business-partner.section.title'
      }
    };
    this.tableConfig = {
      columns: [
        {
          column: 'name',
          type: 'text'
        },
        {
          column: 'addressStreet',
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
      ],
      i18ns: 'i18n.matchmaking.steps.business-partner.table.headers',
      whichColumnFillsWidth: 'harmonized',
      selection: {
        type: 'singleSelect'
      },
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
          i18n: 'i18n.matchmaking.steps.business-partner.table.filters.name',
          items: []
        },
        {
          type: 'freeText',
          category: 'street',
          i18n: 'i18n.matchmaking.steps.business-partner.table.filters.addressStreet',
          items: []
        },
        {
          type: 'freeText',
          category: 'city',
          i18n: 'i18n.matchmaking.steps.business-partner.table.filters.city',
          items: []
        },
        {
          type: 'freeText',
          category: 'country',
          i18n: 'i18n.matchmaking.steps.business-partner.table.filters.country',
          items: []
        },
        {
          type: 'freeText',
          category: 'id',
          i18n: 'i18n.matchmaking.steps.business-partner.table.filters.id',
          items: []
        },
      ],
      connectWithRouter: false,
    } as QdFilterConfigData);
  }

  updateSelectedBusinessPartner($event: QdTableSelectedRows<ownerColumns>): void {
    this.store.dispatch(updateSelectedBusinessPartner({
      selectedBusinessPartner: $event.map(value => value as unknown as BusinessPartner)[0]
    }));
  }

  private displayDetails(data: { rowData: QdTableDataRow<ownerColumns>; index: number }) {
    this.dialogService.open(BusinessPartnerDetailsPopupComponent, {
      dialogSize: QdDialogSize.Default,
      hideCloseHeaderButton: false,
      title: {
        i18n: this.translate.instant('i18n.matchmaking.steps.business-partner.details.popup.name', (data.rowData as BusinessPartner)),
      },
      data: data.rowData,
    });
  }

}
