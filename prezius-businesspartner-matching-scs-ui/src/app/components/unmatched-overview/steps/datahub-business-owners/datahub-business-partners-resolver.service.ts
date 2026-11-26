import { Injectable, inject } from '@angular/core';
import { map, Observable, of } from 'rxjs';
import { QdTableDataResolver, QdTableResolvedData } from '@quadrel-enterprise-ui/framework';
import { ownerColumns } from './datahub-business-partners.component';
import { GetBusinessPartnersPageResponseDto, GetBusinessPartnersUIAPIService } from '../../../../modules/openapi';

@Injectable()
export class DatahubBusinessPartnersDataResolverService implements QdTableDataResolver<ownerColumns> {
  private readonly businessPartnersService: GetBusinessPartnersUIAPIService = inject(GetBusinessPartnersUIAPIService);

  resolve({filter: filterParam, page, size}: { filter: any; page: number; size: number; sort: any }): Observable<QdTableResolvedData<ownerColumns>> {
    if (page === undefined || !size) {
      return of({
        data: [],
        page: page,
        size: size,
        totalElements: 0,
      } as QdTableResolvedData<ownerColumns>);
    }
    return this.businessPartnersService.uiApiBusinesspartnersGet(page, size, JSON.stringify(filterParam), 'body').pipe(
      map((responseDto: GetBusinessPartnersPageResponseDto): QdTableResolvedData<ownerColumns> => {
        return {
          data: responseDto.content ?? [],
          page,
          size,
          totalElements: responseDto.totalElements ?? 0,
        };
      }),
    );
  }

}
