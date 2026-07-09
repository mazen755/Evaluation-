import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ChartMonthly } from './chart-monthly';

describe('ChartMonthly', () => {
  let component: ChartMonthly;
  let fixture: ComponentFixture<ChartMonthly>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ChartMonthly]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ChartMonthly);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
