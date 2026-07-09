import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SubjectGrade } from './subjects-grade';

describe('SubjectGrade', () => {
  let component: SubjectGrade;
  let fixture: ComponentFixture<SubjectGrade>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SubjectGrade]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SubjectGrade);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
