import { HttpClientTestingModule } from '@angular/common/http/testing';
import { RouterTestingModule } from '@angular/router/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ParsingErrorsComponent } from './parsing-errors.component';

describe('ParsingErrorsComponent', () => {
  let component: ParsingErrorsComponent;
  let fixture: ComponentFixture<ParsingErrorsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ParsingErrorsComponent, HttpClientTestingModule, RouterTestingModule]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(ParsingErrorsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
