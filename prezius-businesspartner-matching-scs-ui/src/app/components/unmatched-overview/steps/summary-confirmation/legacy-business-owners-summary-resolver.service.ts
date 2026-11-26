import {inject, Injectable} from '@angular/core';
import {Observable} from 'rxjs';
import {QdTableDataResolver, QdTableResolvedData} from '@quadrel-enterprise-ui/framework';
import {Store} from '@ngrx/store';
import {AppState} from '../../../../store/reducers/app.reducer';
import {ownerColumns} from './summary-confirmation.component';
import {selectedLegacyOwnersSelector} from '../../../../store/selectors/matching.selector';
import {map} from 'rxjs/operators';
import {LegacyOwner} from '../../../../model/matching.model';

@Injectable()
export class LegacyBusinessOwnersSummaryResolverService implements QdTableDataResolver<ownerColumns> {
  private readonly store: Store<AppState> = inject(Store<AppState>);

  resolve(): Observable<QdTableResolvedData<ownerColumns>> {
    return this.store.select(selectedLegacyOwnersSelector).pipe(
      map((owners: LegacyOwner[]) => ({
        data: owners,
        page: 0,
        size: 100,
        totalElements: owners.length
      }))
    );
  }

}
