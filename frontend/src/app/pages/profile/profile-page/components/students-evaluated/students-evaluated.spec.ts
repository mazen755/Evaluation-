import { ComponentFixture, TestBed } from '@angular/core/testing';

import { StudentsEvaluated } from './students-evaluated';

describe('StudentsEvaluated', () => {
  let component: StudentsEvaluated;
  let fixture: ComponentFixture<StudentsEvaluated>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [StudentsEvaluated]
    })
    .compileComponents();

    fixture = TestBed.createComponent(StudentsEvaluated);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
