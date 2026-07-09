import { ComponentFixture, TestBed } from '@angular/core/testing';

import { YearsOfService } from './years-of-service';

describe('YearsOfService', () => {
  let component: YearsOfService;
  let fixture: ComponentFixture<YearsOfService>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [YearsOfService]
    })
    .compileComponents();

    fixture = TestBed.createComponent(YearsOfService);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
