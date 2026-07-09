import { CommonModule, isPlatformBrowser } from '@angular/common';
import { Component, Input, OnInit, PLATFORM_ID, inject } from '@angular/core';
import { StudentService } from '../../service/student-service';

@Component({
  selector: 'app-subject-grades',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './subjects-grade.html',
  styleUrl: './subjects-grade.css'
})
export class SubjectGrade{
  @Input()
  grades: any[] = [];

}
