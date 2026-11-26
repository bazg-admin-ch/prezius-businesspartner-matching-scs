import {TestBed} from '@angular/core/testing';
import {provideHttpClient} from '@angular/common/http';
import {provideHttpClientTesting} from '@angular/common/http/testing';
import {provideRouter} from '@angular/router';
import {POSTBusinessPartnerMatchesUIAPIService} from '../modules/openapi';
import {SubmitMatchingService} from './submit-matching.service';
import {SelectionInfo} from '../model/matching.model';

describe('SubmitMatchingService', (): void => {
  let serviceUnderTest: SubmitMatchingService;
  const apiService: Partial<jest.Mocked<POSTBusinessPartnerMatchesUIAPIService>> = {
    uiApiMatchesPost: jest.fn(),
  };

  beforeEach(async (): Promise<void> => {
    await TestBed.configureTestingModule({
      providers: [
        provideHttpClient(),
        provideHttpClientTesting(),
        provideRouter([]),
        SubmitMatchingService,
        {
          provide: POSTBusinessPartnerMatchesUIAPIService,
          useValue: apiService
        },
      ]
    })
      .compileComponents();

    serviceUnderTest = TestBed.inject(SubmitMatchingService);
  });

  it('should create', (): void => {
    expect(serviceUnderTest).toBeTruthy();
  });

  it('should send the matching data to the backend', (): void => {
    const testSelectionInfo = {
      selectedBusinessPartner: {id: 'BP123'},
      selectedLegacyOwners: [
        {id: 'LO1'},
        {id: 'LO2'},
      ]
    } as SelectionInfo;

    serviceUnderTest.submitPost(testSelectionInfo);
    expect(apiService.uiApiMatchesPost).toHaveBeenCalledTimes(1);

    const payload = (apiService.uiApiMatchesPost as jest.Mock).mock.calls[0][0];

    expect(payload).toEqual({
      businessPartnerId: 'BP123',
      legacyOwnerIds: ['LO1', 'LO2']
    });

  });

});
