import {DatahubBusinessPartnersDataResolverService} from './datahub-business-partners-resolver.service';
import {TestBed} from '@angular/core/testing';
import {provideMockStore} from '@ngrx/store/testing';
import {provideHttpClient} from '@angular/common/http';
import {provideHttpClientTesting} from '@angular/common/http/testing';
import {of} from 'rxjs';
import {GetBusinessPartnersPageResponseDto, GetBusinessPartnersUIAPIService} from '../../../../modules/openapi';
import {QdTableResolvedData} from '@quadrel-enterprise-ui/framework';
import {ownerColumns} from './datahub-business-partners.component';
import DoneCallback = jest.DoneCallback;

describe('DatahubBusinessPartnersDataResolverService', () => {
  const businessPartnerResponse: GetBusinessPartnersPageResponseDto = {
    pageNumber: 1,
    pageSize: 10,
    totalElements: 99,
    totalPages: 10,
    content: [{
      id: 'abc',
      name: 'def',
      addressStreet: 'ghi',
      city: 'jkl',
      country: 'mno',
      zipCode: 'pqr',
      phoneNumber: 'stu',
      email: 'vwx',
    }],
  };
  let service: DatahubBusinessPartnersDataResolverService;
  let mockBusinessPartnersService: Partial<jest.Mocked<GetBusinessPartnersUIAPIService>>;

  beforeEach((): void => {
    mockBusinessPartnersService = {
      uiApiBusinesspartnersGet: jest.fn().mockReturnValue(of(businessPartnerResponse))
    };

    TestBed.configureTestingModule({
      providers: [
        provideHttpClient(),
        provideHttpClientTesting(),
        provideMockStore(),
        {
          provide: GetBusinessPartnersUIAPIService,
          useValue: mockBusinessPartnersService
        },
        DatahubBusinessPartnersDataResolverService,
      ]
    })

    service = TestBed.inject(DatahubBusinessPartnersDataResolverService);
  });

  it('should call http service to fetch data when resolve is called', () => {
    service.resolve({
      filter: 'abc',
      page: 0,
      size: 10,
      sort: 'cba'
    });
    expect(mockBusinessPartnersService.uiApiBusinesspartnersGet).toHaveBeenCalledWith(0, 10, '"abc"', 'body');
  });

  it('should map response to table resolved data when resolve succeeds', (done: DoneCallback) => {
    service.resolve({
      filter: 'abc',
      page: 0,
      size: 10,
      sort: 'cba'
    }).subscribe((value: QdTableResolvedData<ownerColumns>) => {
      expect(value).toEqual({
        data: businessPartnerResponse.content,
        page: 0,
        size: 10,
        totalElements: businessPartnerResponse.totalElements
      });
      done();
    });
  });

  it('should default content to empty array when content is undefined', (done: DoneCallback) => {
    mockBusinessPartnersService.uiApiBusinesspartnersGet!.mockReturnValue(of({
      pageNumber: 1,
      pageSize: 10,
      totalElements: 0,
      totalPages: 0,
      content: undefined,
    } as any));
    service.resolve({
      filter: 'abc',
      page: 0,
      size: 10,
      sort: 'cba'
    }).subscribe((value: QdTableResolvedData<ownerColumns>) => {
      expect(value).toEqual({
        data: [],
        page: 0,
        size: 10,
        totalElements: 0,
      });
      done();
    });
  });

  it('should default totalElements to 0 when totalElements is undefined', (done: DoneCallback) => {
    mockBusinessPartnersService.uiApiBusinesspartnersGet!.mockReturnValue(of({
      pageNumber: 1,
      pageSize: 10,
      totalElements: undefined,
      totalPages: 0,
      content: [],
    } as any));
    service.resolve({
      filter: 'abc',
      page: 0,
      size: 10,
      sort: 'cba'
    }).subscribe((value: QdTableResolvedData<ownerColumns>) => {
      expect(value).toEqual({
        data: [],
        page: 0,
        size: 10,
        totalElements: 0,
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
