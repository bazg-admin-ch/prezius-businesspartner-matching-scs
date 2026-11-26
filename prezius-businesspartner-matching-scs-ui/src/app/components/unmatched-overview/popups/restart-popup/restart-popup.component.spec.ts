import {ComponentFixture, TestBed} from '@angular/core/testing';

import {RestartPopupComponent} from './restart-popup.component';
import {MockStore, provideMockStore} from '@ngrx/store/testing';
import {AppState} from '../../../../store/reducers/app.reducer';
import {DialogRef} from '@angular/cdk/dialog';
import {TranslateNoOpLoader, TranslateLoader, TranslateModule, TranslateService} from '@ngx-translate/core';
import {Router} from '@angular/router';
import {CUSTOM_ELEMENTS_SCHEMA} from '@angular/core';
import {resetState} from '../../../../store/actions/matching.action';
import {ServiceUrlsResponseDto, ServiceUrlsUIAPIService} from "../../../../modules/openapi";
import {of, throwError, EMPTY} from "rxjs";

describe('RestartPopupComponent', () => {
  let component: RestartPopupComponent;
  let fixture: ComponentFixture<RestartPopupComponent>;
  let store: MockStore;
  const dialogMock = {
    close: jest.fn(),
    keydownEvents: EMPTY,
    config: {},
  };
  const routerMock = {
    navigate: jest.fn()
  };
  const serviceUrlsMock = {
    uiApiServiceUrlsGet: jest.fn()
  }

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [
        RestartPopupComponent,
        TranslateModule.forRoot({
          loader: {provide: TranslateLoader, useClass: TranslateNoOpLoader}
        })
      ],
      providers: [
        {
          provide: DialogRef,
          useValue: dialogMock
        },
        {
          provide: Router,
          useValue: routerMock
        },
        TranslateService,
        provideMockStore<AppState>({}),
        {
          provide: ServiceUrlsUIAPIService,
          useValue: serviceUrlsMock
        }
      ],
      schemas: [CUSTOM_ELEMENTS_SCHEMA],
    })
      .compileComponents();

    fixture = TestBed.createComponent(RestartPopupComponent);
    component = fixture.componentInstance;
    store = TestBed.inject(MockStore)
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should restart matching if restart is requested', () => {
    routerMock.navigate.mockResolvedValueOnce(Promise.resolve());

    component.triggerRestart(true);

    expect(routerMock.navigate).toHaveBeenCalledWith(['views/matching/exchange-business-partners']);
  });

  it('should navigate to register-scs if no restart is requested', () => {
    const windowOpenSpy = jest.spyOn(window, 'open');
    windowOpenSpy.mockReturnValueOnce(null);
    const mockRegisterServiceUrl = "register-service-url"
    serviceUrlsMock.uiApiServiceUrlsGet.mockReturnValueOnce(of<ServiceUrlsResponseDto>({
      preziusRegisterServiceBaseUrl: mockRegisterServiceUrl
    }));

    component.triggerRestart(false);

    expect(windowOpenSpy).toHaveBeenCalledWith(`${mockRegisterServiceUrl}/registrations`, "_self");
  });

  it('should navigate to home if an error occurred when trying to fetch the register-scs url', () => {
    routerMock.navigate.mockResolvedValueOnce(true);
    serviceUrlsMock.uiApiServiceUrlsGet.mockReturnValueOnce(throwError(() => new Error('Network Error')));

    component.triggerRestart(false);

    expect(routerMock.navigate).toHaveBeenCalledWith(['']);
  })

  it('should close the popup after routing', () => {
    routerMock.navigate.mockResolvedValueOnce(Promise.resolve());

    component.triggerRestart(true);

    expect(dialogMock.close).toHaveBeenCalled();
  });

  it('should reset state', () => {
    routerMock.navigate.mockResolvedValueOnce(Promise.resolve());
    const dispatchSpy = jest.spyOn(store, 'dispatch');

    component.triggerRestart(true);

    expect(dispatchSpy).toHaveBeenCalledWith(resetState());
  });
});
