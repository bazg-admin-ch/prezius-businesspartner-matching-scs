import {TestBed} from '@angular/core/testing';
import {SubmitMatchingEffect} from './submit-matching.effect';
import {SubmitMatchingService} from '../../services/submit-matching.service';
import {provideMockActions} from '@ngrx/effects/testing';
import {Observable, of, Subject, throwError} from 'rxjs';
import {Action} from '@ngrx/store';
import {provideHttpClient} from '@angular/common/http';
import {provideHttpClientTesting} from '@angular/common/http/testing';
import {provideRouter} from '@angular/router';
import {MockStore, provideMockStore} from '@ngrx/store/testing';
import {submitMatching} from '../actions/matching.action';
import DoneCallback = jest.DoneCallback;

describe('SubmitMatchingEffect', (): void => {
  let actions$: Observable<Action> = new Observable<Action>();
  let component: SubmitMatchingEffect;
  const submitMatchingService: Partial<jest.Mocked<SubmitMatchingService>> = {
    submitPost: jest.fn()
  };
  let store: MockStore;

  beforeEach(async (): Promise<void> => {
    await TestBed.configureTestingModule({
      providers: [
        provideHttpClient(),
        provideHttpClientTesting(),
        provideRouter([]),
        SubmitMatchingEffect,
        provideMockActions(() => actions$),
        {
          provide: SubmitMatchingService,
          useValue: submitMatchingService
        },
        provideMockStore(),
      ]
    })
      .compileComponents();

    component = TestBed.inject(SubmitMatchingEffect);
    store = TestBed.inject(MockStore)
    actions$ = new Subject<Action>();
  });

  it('should create', (): void => {
    expect(component).toBeTruthy();
  });

  it('should use the fail callback on error', (done: DoneCallback): void => {
    submitMatchingService.submitPost!.mockReturnValueOnce(throwError((): Error => new Error('fail')));
    const action = submitMatching({failCallback: (): any => done()} as any);
    component.submitMatching$.subscribe();
    (actions$ as Subject<Action>).next(action);
  });

  it('should use the success callback on error', (done: DoneCallback): void => {
    submitMatchingService.submitPost!.mockReturnValueOnce(of('success'));
    const action = submitMatching({successCallback: (): any => done()} as any);
    component.submitMatching$.subscribe();
    (actions$ as Subject<Action>).next(action);
  });
});
