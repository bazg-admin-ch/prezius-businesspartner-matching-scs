import {inject, Injectable} from '@angular/core';
import {Actions, createEffect, ofType} from '@ngrx/effects';
import {submitMatching} from '../actions/matching.action';
import {mergeMap} from 'rxjs';
import {SubmitMatchingService} from '../../services/submit-matching.service';
import {catchError, map} from 'rxjs/operators';

@Injectable()
export class SubmitMatchingEffect {

  private readonly submitMatchingService: SubmitMatchingService = inject(SubmitMatchingService);
  private readonly actions$: Actions = inject(Actions);

  submitMatching$ = createEffect(() =>
    this.actions$.pipe(
      ofType(submitMatching),
      mergeMap(data =>
        this.submitMatchingService.submitPost(data.payload).pipe(
          map((_: any): any => data.successCallback()),
          catchError((_: any): never[] => {
            data.failCallback();
            return [];
          })
        )),
    )
  );

}
