import {TestBed} from '@angular/core/testing';
import {MockStore, provideMockStore} from '@ngrx/store/testing';
import {provideHttpClient} from '@angular/common/http';
import {provideHttpClientTesting} from '@angular/common/http/testing';
import {QdTableResolvedData} from '@quadrel-enterprise-ui/framework';
import {LegacyBusinessOwnersSummaryResolverService} from './legacy-business-owners-summary-resolver.service';
import {AppState} from '../../../../store/reducers/app.reducer';
import {ownerColumns} from './summary-confirmation.component';
import {of} from 'rxjs';
import DoneCallback = jest.DoneCallback;

describe('LegacyBusinessOwnersSummaryResolverService', () => {
  let service: LegacyBusinessOwnersSummaryResolverService;
  let store: MockStore;

  beforeEach((): void => {
    TestBed.configureTestingModule({
      providers: [
        provideHttpClient(),
        provideHttpClientTesting(),
        LegacyBusinessOwnersSummaryResolverService,
        provideMockStore<AppState>({}),
      ]
    });

    store = TestBed.inject(MockStore);
    service = TestBed.inject(LegacyBusinessOwnersSummaryResolverService);
  });

  it('should create', () => {
    expect(service).toBeTruthy();
  });

  it('should return the selected legacy owners', (done: DoneCallback) => {
    jest.spyOn(store, 'select').mockReturnValue(of([{}, {}]));

    service.resolve().subscribe((value: QdTableResolvedData<ownerColumns>) => {
      expect(value).toEqual({
        data: [{}, {}],
        page: 0,
        size: 100,
        totalElements: 2
      });
      done();
    });
  });

});
