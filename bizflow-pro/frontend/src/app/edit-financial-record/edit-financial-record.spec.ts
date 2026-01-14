import { ComponentFixture, TestBed } from '@angular/core/testing';
import { EditFinancialRecord } from './edit-financial-record';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { HttpClientTestingModule } from '@angular/common/http/testing';

describe('EditFinancialRecord', () => {
  let component: EditFinancialRecord;
  let fixture: ComponentFixture<EditFinancialRecord>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EditFinancialRecord, HttpClientTestingModule],
      providers: [
        { provide: MatDialogRef, useValue: {} },
        { provide: MAT_DIALOG_DATA, useValue: {} }
      ]
    })
      .compileComponents();

    fixture = TestBed.createComponent(EditFinancialRecord);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
