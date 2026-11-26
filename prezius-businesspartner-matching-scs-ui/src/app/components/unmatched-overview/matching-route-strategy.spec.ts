import {MatchingRouteStrategy} from './matching-route-strategy';
import {ActivatedRouteSnapshot} from '@angular/router';

describe('UnmatchedOverviewComponent', (): void => {
  const classUnderTest: MatchingRouteStrategy = new MatchingRouteStrategy();

  it('should create', (): void => {
    expect(classUnderTest).toBeTruthy();
  });

  it('should return false if navigating to matchmaking view', (): void => {
    expect(classUnderTest.shouldReuseRoute(
      {routeConfig: {path: 'views/matching/exchange-business-partners'}} as ActivatedRouteSnapshot,
      {} as ActivatedRouteSnapshot,
    )).toBeFalsy();
  });

  it('should return false if navigating to different page but not matchmaking', (): void => {
    expect(classUnderTest.shouldReuseRoute(
      {routeConfig: {path: 'views/other'}} as ActivatedRouteSnapshot,
      {routeConfig: {path: 'views/noch-was-other'}} as ActivatedRouteSnapshot,
    )).toBeFalsy();
  });

  it('should return true if navigating to same page but not matchmaking', (): void => {
    expect(classUnderTest.shouldReuseRoute(
      {routeConfig: {path: 'views/other'}} as ActivatedRouteSnapshot,
      {routeConfig: {path: 'views/other'}} as ActivatedRouteSnapshot,
    )).toBeTruthy();
  });

  it('should return false on shouldDetach', (): void => {
    expect(classUnderTest.shouldDetach({} as ActivatedRouteSnapshot)).toBeFalsy();
  });

  it('should return false on shouldAttach', (): void => {
    expect(classUnderTest.shouldAttach({} as ActivatedRouteSnapshot)).toBeFalsy();
  });

  it('should return null on retrieve', (): void => {
    expect(classUnderTest.retrieve({} as ActivatedRouteSnapshot)).toBe(null);
  });
});
