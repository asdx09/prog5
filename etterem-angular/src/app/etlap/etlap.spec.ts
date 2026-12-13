import { ComponentFixture, TestBed } from '@angular/core/testing';

import { Etlap } from './etlap';

describe('Etlap', () => {
  let component: Etlap;
  let fixture: ComponentFixture<Etlap>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [Etlap],
    }).compileComponents();

    fixture = TestBed.createComponent(Etlap);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
