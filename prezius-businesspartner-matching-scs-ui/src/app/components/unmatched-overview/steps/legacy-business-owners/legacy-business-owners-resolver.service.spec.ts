import { TestBed } from '@angular/core/testing';
import { provideMockStore } from '@ngrx/store/testing';
import { provideHttpClient } from '@angular/common/http';
import { provideHttpClientTesting } from '@angular/common/http/testing';
import { of } from 'rxjs';
import { GetUnmatchedLegacyOwnersResponseDto, GetUnmatchedLegacyOwnersUIAPIService } from '../../../../modules/openapi';
import { QdTableResolvedData } from '@quadrel-enterprise-ui/framework';
import { LegacyBusinessOwnersDataResolverService } from './legacy-business-owners-resolver.service';
import { ownerColumns } from './legacy-business-owners.component';
import { LegacyOwner } from '../../../../model/matching.model';
import DoneCallback = jest.DoneCallback;

describe('LegacyBusinessOwnersDataResolverService', () => {
  const legacyOwnersResponse: GetUnmatchedLegacyOwnersResponseDto = {
    totalCount: 0,
    pageIndex: 0,
    pageSize: 0,
    items: [{
      id: 'abc',
      name: 'def',
      addressStreet1: 'aa',
      addressStreet2: undefined,
      addressStreet3: 'cc',
      city: 'ghi',
      country: 'jkl',
      zipCode: 'mno',
      phoneNumber1: '01',
      phoneNumber2: '02',
      phoneNumberInternational: '03',
      email: 'pqr',
      registrations: [{
        id: 'stu',
        shabSequenceNumber: 0,
        businessId: 'vwx',
        type: 'LICENCE',
        subType: 'MELTERS_LICENCE',
        registeredOn: 'yzz',
        status: 'ACTIVE'
      }]
    }]
  };
  let service: LegacyBusinessOwnersDataResolverService;
  let mockHttpService: Partial<jest.Mocked<GetUnmatchedLegacyOwnersUIAPIService>>;

  beforeEach((): void => {
    mockHttpService = {
      uiApiLegacyOwnersUnmatchedGet: jest.fn().mockReturnValue(of(legacyOwnersResponse))
    };

    TestBed.configureTestingModule({
      providers: [
        provideHttpClient(),
        provideHttpClientTesting(),
        provideMockStore(),
        {
          provide: GetUnmatchedLegacyOwnersUIAPIService,
          useValue: mockHttpService
        },
        LegacyBusinessOwnersDataResolverService,
      ]
    })

    service = TestBed.inject(LegacyBusinessOwnersDataResolverService);
  });

  it('should call http service to fetch data when resolve is called', () => {
    service.resolve({
      filter: 'abc',
      page: 0,
      size: 10,
      sort: 'cba'
    });
    expect(mockHttpService.uiApiLegacyOwnersUnmatchedGet).toHaveBeenCalledWith(0, 10, '"abc"', 'body');
  });

  it('should map response to table resolved data when resolve succeeds', (done: DoneCallback) => {
    service.resolve({
      filter: 'abc',
      page: 0,
      size: 10,
      sort: 'cba'
    }).subscribe((value: QdTableResolvedData<ownerColumns>) => {
      expect(value).toEqual({
        data: [
          {
            ...legacyOwnersResponse.items[0],
            street: 'aa cc',
            marksAndLicences: 1
          } as LegacyOwner
        ],
        page: 0,
        size: 10,
        totalElements: legacyOwnersResponse.totalCount
      });
      done();
    });
  });

  it('should return empty data when no page given', (done: DoneCallback) => {
    service.resolve({
      filter: 'abc',
      page: undefined,
      size: 10,
      sort: 'cba'
    } as any).subscribe((value: QdTableResolvedData<ownerColumns>) => {
      expect(value).toEqual({
        data: [],
        page: undefined,
        size: 10,
        totalElements: 0,
      });
      done();
    });
  });

  it('should return empty data when no size given', (done: DoneCallback) => {
    service.resolve({
      filter: 'abc',
      page: 0,
      size: undefined,
      sort: 'cba'
    } as any).subscribe((value: QdTableResolvedData<ownerColumns>) => {
      expect(value).toEqual({
        data: [],
        page: 0,
        size: undefined,
        totalElements: 0,
      });
      done();
    });
  });

});
