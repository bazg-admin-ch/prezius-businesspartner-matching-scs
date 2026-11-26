import {ComponentFixture, TestBed} from '@angular/core/testing';

import {SubmitPopupComponent} from './submit-popup.component';
import {DialogRef} from '@angular/cdk/dialog';
import {TranslateNoOpLoader, TranslateLoader, TranslateModule, TranslatePipe, TranslateService} from '@ngx-translate/core';
import {MockStore, provideMockStore} from '@ngrx/store/testing';
import {AppState} from '../../../../store/reducers/app.reducer';
import {CUSTOM_ELEMENTS_SCHEMA} from '@angular/core';
import {RestartPopupComponent} from '../restart-popup/restart-popup.component';
import {QdDialogService, QdDialogSize} from '@quadrel-enterprise-ui/framework';
import {EMPTY} from 'rxjs';

describe('SubmitPopupComponent', () => {
  let component: SubmitPopupComponent;
  let fixture: ComponentFixture<SubmitPopupComponent>;
  const dialogSpy: Partial<jest.Mocked<DialogRef>> = {
    close: jest.fn(),
    keydownEvents: EMPTY,
    config: {
      data: {
        numberOfMarksAndLicences: 0
      }
    }
  };
  let store: MockStore;
  const dialogServiceSpy: Partial<jest.Mocked<QdDialogService>> = {
    open: jest.fn(),
    pageDialogCanClose$: EMPTY,
    clearPageDialogCanClose: jest.fn(),
  }

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [
        SubmitPopupComponent,
        RestartPopupComponent,
        TranslateModule.forRoot({
          loader: {provide: TranslateLoader, useClass: TranslateNoOpLoader}
        })
      ],
      providers: [
        {
          provide: DialogRef,
          useValue: dialogSpy,
        },
        {
          provide: QdDialogService,
          useValue: dialogServiceSpy,
        },
        TranslateService,
        TranslatePipe,
        provideMockStore<AppState>({}),
      ],
      schemas: [
        CUSTOM_ELEMENTS_SCHEMA
      ],
    })
      .compileComponents();

    fixture = TestBed.createComponent(SubmitPopupComponent);
    store = TestBed.inject(MockStore)
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should close the popup on cancel', () => {
    component.cancel();
    expect(dialogSpy.close).toHaveBeenCalled();
  });

  it('should dispatch submitMatching on confirm', () => {
    const dispatchSpy = jest.spyOn(store, 'dispatch');
    component.confirm();
    expect(dispatchSpy).toHaveBeenCalledWith(expect.objectContaining({
      type: '[BusinessPartner] Submit matching'
    }));
  });

  it('should close the popup after successful upload', () => {
    component['uploadSuccessful']();
    expect(dialogSpy.close).toHaveBeenCalled();
  });

  it('should open restart popup after successful upload', () => {
    component['uploadSuccessful']();
    expect(dialogServiceSpy.open).toHaveBeenCalledWith(RestartPopupComponent, {
      dialogSize: QdDialogSize.Small,
      hideCloseHeaderButton: true,
      title: {
        i18n: 'i18n.matchmaking.steps.summary-confirmation.dialog.title',
      }
    });
  });

  it('should close the popup after submitMatching on confirm', () => {
    component.confirm();
    expect(dialogSpy.close).toHaveBeenCalled();
  });

  it('should close the popup on failed upload', () => {
    component['uploadFailed']();
    expect(dialogSpy.close).toHaveBeenCalled();
  });
});
