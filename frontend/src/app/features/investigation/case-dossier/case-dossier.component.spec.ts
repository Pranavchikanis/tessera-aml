import { HttpClientTestingModule } from '@angular/common/http/testing';
import { RouterTestingModule } from '@angular/router/testing';
import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CaseDossierComponent } from './case-dossier.component';

describe('CaseDossierComponent', () => {
  let component: CaseDossierComponent;
  let fixture: ComponentFixture<CaseDossierComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CaseDossierComponent, HttpClientTestingModule, RouterTestingModule]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(CaseDossierComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
