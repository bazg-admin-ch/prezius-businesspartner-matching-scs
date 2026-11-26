import { inject, Injectable } from '@angular/core';
import { map, Observable, of } from 'rxjs';
import { QdTableData, QdTableDataResolver, QdTableResolvedData } from '@quadrel-enterprise-ui/framework';
import { GetUnmatchedLegacyOwnersResponseDto, GetUnmatchedLegacyOwnersUIAPIService, LegacyOwnerDto } from '../../../../modules/openapi';
import { ownerColumns } from './legacy-business-owners.component';
import { LegacyOwner } from '../../../../model/matching.model';

@Injectable()
export class LegacyBusinessOwnersDataResolverService implements QdTableDataResolver<ownerColumns> {
  private readonly unmatchedLegacyOwnersService: GetUnmatchedLegacyOwnersUIAPIService = inject(GetUnmatchedLegacyOwnersUIAPIService);

  resolve({ filter, size, page }: { filter: any; page: number; size: number; sort: any }): Observable<QdTableResolvedData<ownerColumns>> {
    if (page === undefined || !size) {
      return of({
        data: [],
        page: page,
        size: size,
        totalElements: 0,
      } as QdTableResolvedData<ownerColumns>);
    }
    return this.unmatchedLegacyOwnersService.uiApiLegacyOwnersUnmatchedGet(page, size, JSON.stringify(filter), 'body').pipe(
      map((value: GetUnmatchedLegacyOwnersResponseDto): QdTableResolvedData<ownerColumns> => {
        if (!value.items) {
          return {
            data: [],
            page: page,
            size: size,
            totalElements: 0,
          } as QdTableResolvedData<ownerColumns>;
        }
        return {
          data: value.items.map((record: LegacyOwnerDto): LegacyOwner => {
            return {
              ...record,
              street: [
                record.addressStreet1,
                record.addressStreet2,
                record.addressStreet3
              ]
                .filter((street): street is string => Boolean(street))
                .join(' '),
              marksAndLicences: record.registrations.length
            } as LegacyOwner;
          }) as QdTableData<ownerColumns>,
          page,
          size,
          totalElements: value.totalCount
        };
      }),
    );
  }

}
